// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.wpilib.command3.Command;
import org.wpilib.command3.Coroutine;
import org.wpilib.command3.Scheduler;
import org.wpilib.driverstation.RobotState;
import org.wpilib.hardware.hal.HAL;
import org.wpilib.hardware.hal.RobotMode;
import org.wpilib.simulation.DriverStationSim;
import org.wpilib.simulation.SimHooks;

/** Runs the whole robot program against a simulated Driver Station and simulated time. */
class RobotTest {
  private static final double kLoopSeconds = 0.02;
  private static final int kSettleLoops = 5;

  private final Scheduler m_scheduler = Scheduler.getDefault();
  private Robot m_robot;
  private Thread m_robotThread;

  @BeforeEach
  void setUp() {
    assertTrue(HAL.initialize());
    SimHooks.pauseTiming();
    DriverStationSim.resetData();
    m_robot = new Robot();
    m_robotThread = new Thread(m_robot::startCompetition);
    m_robotThread.start();
    SimHooks.waitForProgramStart();
    runLoops();
  }

  @AfterEach
  void tearDown() throws InterruptedException {
    m_robot.endCompetition();
    m_robotThread.join();
    m_robot.close();
    m_scheduler.cancelAll();
    RobotState.clearOpModes();
    DriverStationSim.resetData();
    DriverStationSim.notifyNewData();
    SimHooks.resumeTiming();
  }

  @Test
  void everyModeHasAnOpMode() {
    List<String> names =
        Arrays.stream(DriverStationSim.getOpModeOptions()).map(o -> o.name).sorted().toList();

    assertEquals(List.of("Example Auto", "Example Teleop", "Example Utility"), names);
  }

  @Test
  void nothingMovesWhenTeleopIsEnabled() {
    select(RobotMode.TELEOPERATED, "Example Teleop");
    setEnabled(true);

    assertEquals(List.of("ExampleMechanism[IDLE]"), runningCommands());
  }

  @Test
  void autonomousRunsOnlyWhileEnabledAndSelected() {
    select(RobotMode.AUTONOMOUS, "Example Auto");
    assertEquals(List.of(), runningCommands());

    setEnabled(true);
    assertEquals(List.of("Example Auto", "Example Command"), runningCommands());

    setEnabled(false);
    assertEquals(List.of(), runningCommands());

    // The framework builds a new OpMode after a disable. It must still run exactly one routine.
    setEnabled(true);
    assertEquals(List.of("Example Auto", "Example Command"), runningCommands());

    select(RobotMode.TELEOPERATED, "Example Teleop");
    assertEquals(List.of("ExampleMechanism[IDLE]"), runningCommands());
  }

  @Test
  void utilityCancelsRunningCommands() {
    Command command = Command.noRequirements(Coroutine::park).named("Left Over");
    m_scheduler.schedule(command);
    runLoops();
    assertTrue(m_scheduler.isRunning(command));

    select(RobotMode.UTILITY, "Example Utility");
    setEnabled(true);

    assertFalse(m_scheduler.isScheduledOrRunning(command));
    assertEquals(List.of("ExampleMechanism[IDLE]"), runningCommands());
  }

  /** Names of the commands that own this robot's mechanism, from outermost to innermost. */
  private List<String> runningCommands() {
    // Ask the mechanism, not the scheduler: the default scheduler is shared by the whole test JVM.
    return m_robot.getRobotContainer().getExampleMechanism().getRunningCommands().stream()
        .map(Command::name)
        .toList();
  }

  private static void select(RobotMode mode, String name) {
    long id =
        Arrays.stream(DriverStationSim.getOpModeOptions())
            .filter(option -> option.name.equals(name))
            .findFirst()
            .orElseThrow()
            .id;
    DriverStationSim.setDsAttached(true);
    DriverStationSim.setRobotMode(mode);
    DriverStationSim.setOpMode(id);
    DriverStationSim.notifyNewData();
    runLoops();
  }

  private static void setEnabled(boolean enabled) {
    DriverStationSim.setEnabled(enabled);
    DriverStationSim.notifyNewData();
    runLoops();
  }

  private static void runLoops() {
    SimHooks.stepTiming(kLoopSeconds * kSettleLoops);
  }
}
