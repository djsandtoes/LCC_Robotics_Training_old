// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

public class ShooterLauncher extends SubsystemBase {
  /** Creates a new ExampleSubsystem. */
  private SparkMax motor;

  public ShooterLauncher() {
    motor = new SparkMax(4, MotorType.kBrushless);
    //motor.set(-0.02);
  }
  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }

  public void SetSpeed (double speed) {
  motor.set(speed);
  SmartDashboard.putNumber("Launcher Motor Speed", motor.get());
}
public double getSpeed() {
    return motor.get();
}
public Command Halt() {
  return runOnce(() -> SetSpeed(0));
}
public Command LauncherForward() {
  return runOnce(() -> SetSpeed(ShooterConstants.LAUNCHER_FORWARD));
}
public Command LauncherBackwards() {
    return runOnce(() -> SetSpeed(ShooterConstants.LAUNCHER_BACKWARDS));
}
public Command LauncherSetSpeed() {
  return runOnce(() -> SetSpeed(SmartDashboard.getNumber("Launcher Motor Speed", 0.0)));
}


  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    //SmartDashboard.putNumber("Launcher Motor Speed", motor.get());
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
