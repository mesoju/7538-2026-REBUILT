// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utility;

import java.util.Optional;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import frc.robot.Constants;

/** Add your docs here. */
public class pose2Dutility {

    private Pose2d currentPose2d;
    private Pose2d turretPose2d;

    private Optional<Alliance> alliance;
    private Alliance color;

    private boolean isTurretBusy = false;

    // Constructors 
    public pose2Dutility() {
        this.alliance = DriverStation.getAlliance();
        this.currentPose2d = new Pose2d();

        
    }

    public pose2Dutility(Optional<Alliance> alliance) {
        this.alliance = alliance;
        setAllianceColor();
    }

    // Private Methods
    private void setAllianceColor() {
        if (this.alliance.isPresent()) {
            this.color = this.alliance.get();
        } else {
            this.color = Alliance.Blue;
        }
    }

    // Public Methods
    public void updatePose2D(Pose2d visionPose2d) {
        currentPose2d = visionPose2d;
        double theta = currentPose2d.getRotation().getRadians();
        turretPose2d = new Pose2d(currentPose2d.getX() + Constants.TurretConstants.turretOffsets[0] * Math.cos(theta) - Constants.TurretConstants.turretOffsets[2] * Math.sin(theta),
         currentPose2d.getY() + Constants.TurretConstants.turretOffsets[0] * Math.sin(theta) + Constants.TurretConstants.turretOffsets[2] * Math.cos(theta),
          currentPose2d.getRotation());
    }

    public void updateAlliance(Optional<Alliance> alliance) {
        this.alliance = alliance;
        setAllianceColor();
    }

    public double getMagnitudeToPositionTurret(double[] position) {
        double magnitude = -1;
        //double[] Pose2dPosition = {currentPose2d.getX(), currentPose2d.getY()};
        double[] hubOffsetRelativeToRobot = {turretPose2d.getX() - position[0], turretPose2d.getY() - position[1]};
        
        magnitude = Math.sqrt(Math.pow(position[0] - hubOffsetRelativeToRobot[0], 2) + Math.pow(position[1] - hubOffsetRelativeToRobot[1], 2));

        return magnitude;
    }

    public double getAngleToPositionTurret(double[] position) {
        double angle = -1;

        double robotAngle = currentPose2d.getRotation().getDegrees();
        double[] hubOffsetRelativeToRobot = {turretPose2d.getX() - position[0], turretPose2d.getY() - position[1]};

        double atanAngle = Math.atan2(hubOffsetRelativeToRobot[0], hubOffsetRelativeToRobot[1]);
        
        angle = Math.toDegrees(atanAngle) - robotAngle;

        return angle;
    }
}
