// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.mechanisms.ExampleMechanism;
import org.wpilib.command3.Command;

/** Factories for autonomous commands. Autonomous OpModes schedule these. */
public final class Autos {
  /**
   * Example static factory for an autonomous command.
   *
   * @param mechanism the mechanism the routine controls
   * @return a command that owns the mechanism for the whole routine
   */
  public static Command exampleAuto(ExampleMechanism mechanism) {
    return Command.sequence(mechanism.exampleMethodCommand(), mechanism.exampleCommand())
        .named("Example Auto");
  }

  private Autos() {
    throw new UnsupportedOperationException("This is a utility class!");
  }
}
