// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.MotorSpeedConstants;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

public class ExampleSubsystem extends SubsystemBase {
  /** Creates a new ExampleSubsystem. */
  private SparkMax motor;

  public ExampleSubsystem() {
    motor = new SparkMax(20, MotorType.kBrushless);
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
}
public Command walkForward() {
  return runOnce(() -> SetSpeed(MotorSpeedConstants.WALK_FORWARD));
}
public Command runForward() {
  return runOnce(() -> SetSpeed(MotorSpeedConstants.RUN_FORWARD));
}
public Command crawlBackward() {
  return runOnce(() -> SetSpeed(MotorSpeedConstants.CRAWL_BACKWARD));
}
public Command walkBackward() {
  return runOnce(() -> SetSpeed(MotorSpeedConstants.WALK_BACKWARD));
}
public Command runBackward() {
  return runOnce(() -> SetSpeed(MotorSpeedConstants.RUN_BACKWARD));
}
public Command Halt() {
  return runOnce(() -> SetSpeed(0));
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
    SmartDashboard.putNumber("Motor Speed", motor.get());
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
