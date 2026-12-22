// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.mechanisms;

/**
 * Hardware interface for {@link ExampleMechanism}. All sensor reads and actuator writes go through
 * an implementation of this interface, so the mechanism runs unchanged on real hardware, simulated
 * hardware, or none.
 */
public interface ExampleMechanismIO {
  /** Everything the mechanism reads from hardware. Give every field a safe default. */
  class ExampleMechanismIOInputs {
    /** Whether the hardware is responding. */
    public boolean connected = false;

    /** Whether the example digital sensor is triggered. */
    public boolean sensorTriggered = false;
  }

  /**
   * Reads the hardware into the inputs object. Called once per loop. Do not command actuators here.
   *
   * @param inputs the inputs to update
   */
  void updateInputs(ExampleMechanismIOInputs inputs);

  // Add one void method per actuator action here, for example setVoltage(double volts).
}
