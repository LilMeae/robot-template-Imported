// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.mechanisms;

/** Simulated hardware for {@link ExampleMechanism}. */
public class ExampleMechanismIOSim implements ExampleMechanismIO {
  private boolean m_sensorTriggered = false;

  @Override
  public void updateInputs(ExampleMechanismIOInputs inputs) {
    // Step any physics simulation here, before reading from it.
    inputs.connected = true;
    inputs.sensorTriggered = m_sensorTriggered;
  }

  /**
   * Sets the state of the simulated sensor.
   *
   * @param triggered whether the sensor is triggered
   */
  public void setSensorTriggered(boolean triggered) {
    m_sensorTriggered = triggered;
  }
}
