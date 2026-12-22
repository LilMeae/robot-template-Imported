// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.mechanisms;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

/** An example mechanism with no hardware. */
public class ExampleMechanism implements Mechanism {
  /** Creates a new ExampleMechanism. */
  public ExampleMechanism() {}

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
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  /**
   * Reads sensors and updates cached state. Commands v3 mechanisms have no periodic() method, so
   * RobotContainer calls this once per loop before the scheduler runs. Do not command actuators
   * here.
   */
  public void updateInputs() {}

  /** Updates simulated hardware. RobotContainer calls this once per loop in simulation only. */
  public void updateSimulation() {}
}
