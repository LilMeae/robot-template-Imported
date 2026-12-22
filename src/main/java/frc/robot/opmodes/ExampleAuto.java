// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.opmodes;

import frc.robot.Robot;
import frc.robot.commands.Autos;
import org.wpilib.command3.Command;
import org.wpilib.command3.Scheduler;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.OpMode;

/** Example autonomous OpMode. Select it on the Driver Station. */
@Autonomous(name = "Example Auto")
public class ExampleAuto implements OpMode {
  private final Command m_autonomousCommand;

  /**
   * Creates the OpMode. The framework calls this when the OpMode is selected, while disabled.
   *
   * @param robot the robot whose mechanisms this OpMode uses
   */
  public ExampleAuto(Robot robot) {
    m_autonomousCommand = Autos.exampleAuto(robot.getRobotContainer().getExampleMechanism());
  }

  @Override
  public void start() {
    // Schedule here instead of binding a trigger in the constructor. The framework constructs the
    // OpMode again after every disable, and constructor bindings would accumulate.
    // The scheduler cancels the command when this OpMode is no longer selected.
    Scheduler.getDefault().schedule(m_autonomousCommand);
  }
}
