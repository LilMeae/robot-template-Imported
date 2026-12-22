// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.mechanisms;

/**
 * Does nothing, and leaves every input at its default. Use it when the hardware of {@link
 * ExampleMechanism} is not on the robot.
 */
public class ExampleMechanismIOBlank implements ExampleMechanismIO {
  @Override
  public void updateInputs(ExampleMechanismIOInputs inputs) {}
}
