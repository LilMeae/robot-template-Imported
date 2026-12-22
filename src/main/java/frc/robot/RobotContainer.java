// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.mechanisms.ExampleMechanism;
import frc.robot.mechanisms.ExampleMechanismIOBlank;
import frc.robot.mechanisms.ExampleMechanismIOSim;
import org.wpilib.command3.Trigger;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.framework.RobotBase;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * mechanisms, commands, and trigger mappings) should be declared here. Autonomous routines and
 * other mode-specific behavior belong in {@link frc.robot.opmodes}.
 */
public class RobotContainer {
  // The robot's mechanisms are defined here...
  private final ExampleMechanism m_exampleMechanism;

  // Replace with CommandGamepad or CommandJoystick if needed
  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  /** The container for the robot. Contains mechanisms, OI devices, and trigger bindings. */
  public RobotContainer() {
    // Choose the hardware implementation for each mechanism. The example has no real hardware, so
    // it uses the blank one on the robot. Replace that with the real implementation.
    m_exampleMechanism =
        new ExampleMechanism(
            RobotBase.isReal() ? new ExampleMechanismIOBlank() : new ExampleMechanismIOSim());

    // Idle until a command is requested, so that nothing moves on enable. Set this explicitly: the
    // scheduler runs no default command for a mechanism that never had one set.
    m_exampleMechanism.setDefaultCommand(m_exampleMechanism.idle());

    // Configure the trigger bindings
    configureBindings();
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link org.wpilib.command3.button.CommandGenericHID}'s
   * subclasses for {@link CommandXboxController Xbox}/{@link
   * org.wpilib.command3.button.CommandGamepad generic gamepad} controllers or {@link
   * org.wpilib.command3.button.CommandJoystick Flight joysticks}.
   */
  private void configureBindings() {
    // Schedule `exampleCommand` when `exampleCondition` changes to `true`
    new Trigger(m_exampleMechanism::exampleCondition).onTrue(m_exampleMechanism.exampleCommand());

    // Schedule `exampleMethodCommand` when the Xbox controller's B button is pressed,
    // cancelling on release.
    m_driverController.b().whileTrue(m_exampleMechanism.exampleMethodCommand());
  }

  /** Updates every mechanism's inputs. Called once per loop, before the scheduler runs. */
  public void updateInputs() {
    m_exampleMechanism.updateInputs();
  }

  /**
   * Returns the example mechanism, for use by OpModes.
   *
   * @return the example mechanism
   */
  public ExampleMechanism getExampleMechanism() {
    return m_exampleMechanism;
  }
}
