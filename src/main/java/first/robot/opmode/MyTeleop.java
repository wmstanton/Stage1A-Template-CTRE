/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.opmode;

import first.robot.Robot;
import org.wpilib.driverstation.XboxController;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

@Teleop
public class MyTeleop extends PeriodicOpMode {
  private final Robot robot;
  private final XboxController operator = new XboxController(0);

  /** The Robot instance is passed into the opmode via the constructor. */
  public MyTeleop(Robot robot) {
    this.robot = robot;
  }

  @Override
  public void periodic() {
    /* Called periodically (set time interval) while the robot is enabled. */
    robot.drivetrain.arcadeDrive(-operator.getLeftY(), -operator.getRightX());

    if (operator.getRightBumperButton()) {
      // launch
      robot.intakeLauncher.setThrottle(0.9);
      robot.feeder.setThrottle(0.75);
    } else if (operator.getLeftBumperButton()) {
      // intake
      robot.intakeLauncher.setThrottle(0.8);
      robot.feeder.setThrottle(-1.0);
    } else if (operator.getAButton()) {
      // outake
      robot.intakeLauncher.setThrottle(-0.8);
      robot.feeder.setThrottle(1.0);
    } else {
      // stop
      robot.intakeLauncher.setThrottle(0.0);
      robot.feeder.setThrottle(0.0);
    }
  }
}
