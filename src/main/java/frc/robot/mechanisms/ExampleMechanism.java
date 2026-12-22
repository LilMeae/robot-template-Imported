// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.mechanisms;

import frc.robot.mechanisms.ExampleMechanismIO.ExampleMechanismIOInputs;
import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

/** An example mechanism. All hardware access goes through its {@link ExampleMechanismIO}. */
public class ExampleMechanism implements Mechanism {
  private final ExampleMechanismIO m_io;
  private final ExampleMechanismIOInputs m_inputs = new ExampleMechanismIOInputs();

  /**
   * Creates a new ExampleMechanism.
   *
   * @param io the real, simulated, or blank hardware to use
   */
  public ExampleMechanism(ExampleMechanismIO io) {
    m_io = io;
  }

  /**
   * Example one-shot command factory. The command finishes when its body returns.
   *
   * @return a command that requires this mechanism
   */
  public Command exampleMethodCommand() {
    // Mechanism.run implicitly requires `this` mechanism.
    return run(coroutine -> {
          /* one-time action goes here */
        })
        .named("Example Method Command");
  }

  /**
   * Example long-running command factory. The command runs until it is interrupted or canceled.
   *
   * @return a command that requires this mechanism
   */
  public Command exampleCommand() {
    return run(coroutine -> {
          /* one-time setup goes here */
          while (true) {
            /* repeated work goes here */
            coroutine.yield();
          }
        })
        .whenExited(
            () -> {
              /* return the mechanism to its safe state here; also runs on cancellation */
            })
        .named("Example Command");
  }

  /**
   * An example method querying a boolean state of the mechanism (for example, a digital sensor).
   *
   * @return value of some boolean mechanism state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Read the cached inputs, never the hardware, so that a whole loop sees the same value.
    return m_inputs.connected && m_inputs.sensorTriggered;
  }

  /**
   * Reads the hardware into the cached inputs. Commands v3 mechanisms have no periodic() method, so
   * RobotContainer calls this once per loop before the scheduler runs. Do not command actuators
   * here.
   */
  public void updateInputs() {
    m_io.updateInputs(m_inputs);
  }
}
