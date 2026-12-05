package org.firstinspires.ftc.teamcode;

public class ShootOnTheMove {
    Team4602HM2027 robot = new Team4602HM2027();

    findShooterVelocity VelocityCalc = new findShooterVelocity(robot);

    public final  int hub1RedXPos = 58;
    public final int hub1RedYPos = 51;

    public final int hub2RedXPos = 58;
    public final int hub2RedYPos = 93;

    public double turretAngle(double xPos, double yPos) {
        double targetX = hub1RedXPos - xPos;
        double targetY = hub1RedYPos - yPos;

        // Calculate the ideal exit velocity magnitude (based on distance)
        double idealSpeed = VelocityCalc.velocityCalc(targetX, targetY, true);

        //Vector2d targetVector = targetPosition.div(distance).times(idealSpeed);
        return 0;
    }
}
