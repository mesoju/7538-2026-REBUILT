// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.TurretSubsystems;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import frc.robot.Constants.MotorConstants;
import frc.robot.Constants.EncoderConstants;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;


public class TurretRotationSubsystem extends SubsystemBase {

  TalonFX turretRotationMotor = new TalonFX(MotorConstants.TURRET_ROTATION_MOTOR_ID, CANBus.roboRIO());
  CANcoder turretRotationCANCoder = new CANcoder(EncoderConstants.ROTATION_ENCODER_ID, CANBus.roboRIO());
  DigitalInput turretRotationLimitSwitch = new DigitalInput(0);

  PIDController pid = new PIDController(0, 0, 0);

  private Double turretRotationLowerBound = null; // 0.0
  private Double turretRotationUpperBound = null; // 4.3

  private boolean isTurretBusy = false;

  /** Creates a new TurretRotationSubsystem. */
  public TurretRotationSubsystem() {}

  public void forceRotationMotorSpeed(double speed) {
    turretRotationMotor.set(speed);
    
    //System.out.println(turretRotationCANCoder.getPosition());
  }

  public void setRotationMotorSpeed(double speed) {
    if (!isTurretBusy) {
      if (turretRotationLowerBound != null && turretRotationUpperBound != null) {
          if ((turretRotationCANCoder.getPosition().getValueAsDouble() < turretRotationUpperBound && (turretRotationCANCoder.getPosition().getValueAsDouble() > turretRotationLowerBound))) {
            turretRotationMotor.set(speed);
          } else {
            turretRotationMotor.set(0);
          }
        } else {
          turretRotationMotor.set(speed);
        }
    }
  }

  public void zeroEncoder() {
    isTurretBusy = true;

    turretRotationCANCoder.setPosition(0);
    turretRotationLowerBound = 0.0;
    turretRotationUpperBound = 4.3;
  }
  
}
