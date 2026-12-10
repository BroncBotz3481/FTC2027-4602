package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class AutoAimNoOffsets {
    Team4602HM2027 robot = new Team4602HM2027();
    final double POD_DIAMETER = 1.8898;

    final double GearRatio = 3.0/2.0;
    final double numTicsTurret = 383.6 * GearRatio;
    public final  int hub1RedXPos = 58;
    public final int hub1RedYPos = 51;

    public final int hub2RedXPos = 58;
    public final int hub2RedYPos = 93;

    public final  int hub1BlueXPos = 86;
    public final int hub1BlueYPos = 51;

    public final int hub2BlueXPos = 86;
    public final int hub2BlueYPos = 93;


    public final int minTurn = -90;
    public final int maxTurn = 90;

    public AutoAimNoOffsets(Team4602HM2027 robot){
        this.robot = robot;
    }

    public int TurretAim(double xPos, double yPos,boolean isRed) {
    public int TurretAim(double xPos, double yPos, double heading, boolean isRed) {

        int targetTicks = findTurretTicks(xPos,yPos,heading, isRed);

        return targetTicks;
    }

    public int findTurretTicks(double posX , double posY, double heading, boolean isRed){
        double angleToHub = 0;

        double headingRad = Math.toRadians(heading);
        double turretOffset = 3.0;

        double turretX = posX - (turretOffset * Math.sin(headingRad));
        double turretY = posY + (turretOffset * Math.cos(headingRad));

        double maxCorrectionInches = 5;

        double posCorrection =  (1 - (hub1RedXPos - posX)/24) * maxCorrectionInches;

        double negCorrection = -(1 - (hub1RedXPos - posX)/24) * maxCorrectionInches;

        if(isRed && posY<72) {
            angleToHub = Math.toDegrees(Math.atan2(hub1RedYPos - posY, hub1RedXPos - posX));
        } else if(isRed&& posY>72) {

            angleToHub = Math.toDegrees(Math.atan2(hub2RedYPos - posY, hub2RedXPos - posX));
        } else if(!isRed && posY<72) {
            angleToHub = Math.toDegrees(Math.atan2(hub1BlueYPos - posY, hub1BlueXPos - posX));
        } else{
            angleToHub = Math.toDegrees(Math.atan2(hub2BlueYPos - posY, hub2BlueXPos - posX));
        }

        double relativeAngle = (angleToHub - heading) + 180;

        relativeAngle = changeAngle(relativeAngle);

        //relativeAngle = -relativeAngle;

        if(relativeAngle > minTurn && relativeAngle < maxTurn){
            return angleToTicks(relativeAngle);
        }
        else{
            return robot.Turret.getCurrentPosition();
        }
    }
    int angleToTicks(double angle) {
        return (int) Math.round(angle * numTicsTurret / 360);
    }

    //this makes it so the angle is always between 0 - +- 180 degrees so it goes the shortest path
    public double changeAngle(double relativeAngle){
        if(relativeAngle > 180){
            relativeAngle = relativeAngle - 360;
        }
        else if(relativeAngle < -180){
            relativeAngle = relativeAngle + 360;
        }
        return relativeAngle;
    }

}
