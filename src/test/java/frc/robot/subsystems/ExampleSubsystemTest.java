// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.wpilib.hardware.hal.HAL;
import org.wpilib.command2.Command;
import org.wpilib.command2.CommandScheduler;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ExampleSubsystemTest {
  private ExampleSubsystem m_subsystem;

  @BeforeEach
  void setUp() {
    assertTrue(HAL.initialize(500, 0));
    m_subsystem = new ExampleSubsystem();
  }

  @AfterEach
  void tearDown() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Test
  void exampleConditionStartsFalse() {
    assertFalse(m_subsystem.exampleCondition());
  }

  @Test
  void exampleMethodCommandRequiresItsSubsystem() {
    Command command = m_subsystem.exampleMethodCommand();

    assertTrue(command.getRequirements().contains(m_subsystem));
  }

  @Test
  void exampleMethodCommandFinishesAfterOneRun() {
    Command command = m_subsystem.exampleMethodCommand();

    CommandScheduler.getInstance().schedule(command);
    CommandScheduler.getInstance().run();

    assertTrue(command.isFinished());
  }
}
