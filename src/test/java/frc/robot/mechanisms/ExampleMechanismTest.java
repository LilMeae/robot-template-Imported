// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.mechanisms;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.wpilib.command3.Command;
import org.wpilib.command3.Scheduler;
import org.wpilib.hardware.hal.HAL;
import org.wpilib.hardware.hal.RobotMode;
import org.wpilib.simulation.DriverStationSim;

class ExampleMechanismTest {
  private final Scheduler m_scheduler = Scheduler.getDefault();
  private ExampleMechanismIOSim m_io;
  private ExampleMechanism m_mechanism;

  @BeforeEach
  void setUp() {
    assertTrue(HAL.initialize());
    m_io = new ExampleMechanismIOSim();
    m_mechanism = new ExampleMechanism(m_io);
    // Commands that require a mechanism cannot run while the robot is disabled.
    setEnabled(true);
  }

  @AfterEach
  void tearDown() {
    m_scheduler.cancelAll();
    DriverStationSim.resetData();
    DriverStationSim.notifyNewData();
  }

  @Test
  void exampleConditionStartsFalse() {
    assertFalse(m_mechanism.exampleCondition());
  }

  @Test
  void exampleConditionFollowsSensorAfterUpdate() {
    m_io.setSensorTriggered(true);
    // Only the cached inputs count, so nothing changes until they are updated.
    assertFalse(m_mechanism.exampleCondition());

    m_mechanism.updateInputs();

    assertTrue(m_mechanism.exampleCondition());
  }

  @Test
  void exampleConditionIsFalseWithoutHardware() {
    ExampleMechanism mechanism = new ExampleMechanism(new ExampleMechanismIOBlank());

    mechanism.updateInputs();

    assertFalse(mechanism.exampleCondition());
  }

  @Test
  void exampleMethodCommandRequiresItsMechanism() {
    Command command = m_mechanism.exampleMethodCommand();

    assertTrue(command.requires(m_mechanism));
  }

  @Test
  void exampleMethodCommandFinishesAfterOneRun() {
    Command command = m_mechanism.exampleMethodCommand();

    assertTrue(m_scheduler.schedule(command).successful());
    assertTrue(m_scheduler.isScheduled(command));
    m_scheduler.run();

    assertFalse(m_scheduler.isScheduledOrRunning(command));
  }

  @Test
  void exampleCommandRunsUntilInterrupted() {
    Command command = m_mechanism.exampleCommand();
    m_scheduler.schedule(command);
    m_scheduler.run();
    m_scheduler.run();
    assertTrue(m_scheduler.isRunning(command));

    m_scheduler.schedule(m_mechanism.exampleMethodCommand());
    m_scheduler.run();

    assertFalse(m_scheduler.isScheduledOrRunning(command));
  }

  @Test
  void disablingCancelsRunningCommand() {
    Command command = m_mechanism.exampleCommand();
    m_scheduler.schedule(command);
    m_scheduler.run();
    assertTrue(m_scheduler.isRunning(command));

    setEnabled(false);
    m_scheduler.run();

    assertFalse(m_scheduler.isScheduledOrRunning(command));
  }

  @Test
  void commandCannotBeScheduledWhileDisabled() {
    setEnabled(false);

    assertFalse(m_scheduler.schedule(m_mechanism.exampleCommand()).successful());
  }

  private static void setEnabled(boolean enabled) {
    DriverStationSim.setDsAttached(true);
    DriverStationSim.setRobotMode(RobotMode.TELEOPERATED);
    DriverStationSim.setEnabled(enabled);
    DriverStationSim.notifyNewData();
  }
}
