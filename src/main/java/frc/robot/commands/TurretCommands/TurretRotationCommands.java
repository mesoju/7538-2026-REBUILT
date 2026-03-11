// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.TurretCommands;

import java.util.function.DoubleSupplier;
import java.util.function.BooleanSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.TurretSubsystems.TurretRotationSubsystem;

/** An example command that uses an example subsystem. */
public class TurretRotationCommands extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")

  private final TurretRotationSubsystem m_subsystem;
  private BooleanSupplier zeroButton;
  private DoubleSupplier rightAzimuth;

  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public TurretRotationCommands(TurretRotationSubsystem subsystem, DoubleSupplier RightAzimuth, BooleanSupplier zeroButton) {
    this.zeroButton = zeroButton;
    this.rightAzimuth = RightAzimuth;

    m_subsystem = subsystem;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(subsystem);
  }
  


  @Override
  public void execute(){

    double rightAzimuthDouble = rightAzimuth.getAsDouble();

    if (zeroButton.getAsBoolean()) {
      m_subsystem.zeroEncoder();
    }

    if (rightAzimuthDouble == 90) {
      m_subsystem.setRotationMotorSpeed(-0.2); // CW
    } else if (rightAzimuthDouble == 270) {
      m_subsystem.setRotationMotorSpeed(0.2); //CCW
    } else {
      m_subsystem.setRotationMotorSpeed(0);
    }

  }





  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
