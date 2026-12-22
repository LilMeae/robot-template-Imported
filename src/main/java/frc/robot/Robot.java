// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.util.SchedulerTelemetry;
import org.wpilib.command3.Scheduler;
import org.wpilib.driverstation.DriverStation;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.system.DataLogManager;

/**
 * The main robot class. It runs the command scheduler and telemetry on every loop. Mode-specific
 * behavior belongs in the OpMode classes in {@link frc.robot.opmodes}, which the framework finds
 * automatically. If you change the name of this class or the package after creating this project,
 * you must also update the Main.java file in the project.
 */
public class Robot extends OpModeRobot {
  private final RobotContainer m_robotContainer;
  private final SchedulerTelemetry m_schedulerTelemetry;

  /**
   * This function is run when the robot is first started up and should be used for any
   * initialization code.
   */
  public Robot() {
    // Record Driver Station state, joystick data, and scheduler activity.
    DriverStation.startDataLog(DataLogManager.getLog());
    m_schedulerTelemetry = new SchedulerTelemetry(Scheduler.getDefault(), DataLogManager.getLog());

    // Instantiate our RobotContainer. This creates the mechanisms and performs all our button
    // bindings. It must happen here so that the bindings are global instead of OpMode-scoped.
    m_robotContainer = new RobotContainer();
  }

  /**
   * Returns the container that owns the mechanisms, for use by OpModes.
   *
   * @return the robot container
   */
  public RobotContainer getRobotContainer() {
    return m_robotContainer;
  }

  /**
   * This function is called every 20 ms, no matter the mode. Use this for items like diagnostics
   * that you want ran during disabled, autonomous, teleoperated and utility.
   *
   * <p>This runs after the OpMode periodic functions.
   */
  @Override
  public void robotPeriodic() {
    // Read sensors first so that triggers and commands use this loop's data.
    m_robotContainer.updateInputs();

    // Runs the Scheduler. This is responsible for polling triggers, adding newly-scheduled
    // commands, running already-scheduled commands, and removing finished or interrupted commands.
    // This must be called from the robot's periodic block in order for anything in the
    // Command-based framework to work.
    Scheduler.getDefault().run();

    m_schedulerTelemetry.update();
  }

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {
    m_robotContainer.updateSimulation();
  }
}
