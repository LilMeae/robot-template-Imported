// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.opmodes;

import org.wpilib.command3.Scheduler;
import org.wpilib.opmode.OpMode;
import org.wpilib.opmode.Utility;

/** Example utility OpMode, for bench testing. Utility mode replaces the old test mode. */
@Utility(name = "Example Utility")
public class ExampleUtility implements OpMode {
  @Override
  public void start() {
    // Cancels all running commands at the start of utility mode.
    Scheduler.getDefault().cancelAll();
  }
}
