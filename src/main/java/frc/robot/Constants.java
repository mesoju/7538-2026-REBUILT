// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.security.PublicKey;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public final class MotorConstants {
    public static final int INTAKE_DEPLOY_LEFT_MOTOR_ID = 14;
    public static final int INTAKE_DEPLOY_RIGHT_MOTOR_ID = 15;
    public static final int INTAKE_DRIVE_MOTOR_ID = 16;

    public static final int SPINDEXER_MOTOR_ID = 18;

    public static final int FEEDER_MOTOR_ID = 19;
    
    public static final int TURRET_SHOOTER_MOTOR_ID = 20;
    public static final int TURRET_ROTATION_MOTOR_ID = 21;
    public static final int TURRET_HOOD_MOTOR_ID = 22; // REV SparkMax Motor

    }



  public final class EncoderConstants {
    public static final int INTAKE_DEPLOY_CANCODER_ID = 17;

    public static final int ROTATION_ENCODER_ID = 23;
    public static final int HOOD_ENCODER_ID = 24;
    
    public static final double ENCODER_ROTATIONS_TO_ONE_TURRET_ROTATION = 4.3333;
    public static final double ONE_ENCODER_ROTATION_TO_TURRET_DEGREES = 83.0769;
    //40 : 195
    // 20 : 1

    }


  
  public final class ShooterConstants {
    public static final double kFlywheelKs = 100.0; // V
    public static final double kFlywheelKv = 100.0; // V/RPM
    public static final double kFlywheelKa = 100.0; // V/ (RPM/s)
    // Max setpoint for joystick control in RPM
    public static final double kMaxSetpointValue = 1;
  }

  public final class TurretConstants {
    public static final double kTurretkP = 1;
    public static final double kTurretkI = 1;
    public static final double kTurretkD = 1;

    public static final double[] turretOffsets = {-4.75, 24, -5.25};
  }

  public final class FieldQuadrants {
    // in meters
    public static final double[] BlueAllyHub = {4.6228, 4.0259}; // X represents longest side! Y is the width relative to the driver.
    public static final double[] RedAllyHub = {4.6228, 4.0259};

  }

  public final class FieldDimensions {
    public static final double FieldX = 16.5354;
    public static final double FieldY = 8.0518;
  }
}
