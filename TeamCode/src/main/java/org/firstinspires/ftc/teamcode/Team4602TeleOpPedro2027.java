
package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.util.Range.clip;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.pedro.Constants;


@TeleOp (name = "PedroTele", group = "4602")
public class Team4602TeleOpPedro2027 extends OpMode {

    Team4602HM2027 robot = new Team4602HM2027();

    double turretD = 0.0017;

    double turretP = 0.034;

    int turretTargetPosition = 0;

    double turretLastError = 0;

    double turretError = 0;

    int turretTolerance = 3;

    double shooterkS = 0.090010;

    double shooterkV = 0.000331;
    double shooterP = 0.000970;

    int regressionVelocity = 1040;

    boolean manualMode = true;

    boolean turretCooked = false;

    ElapsedTime timer = new ElapsedTime();

    private Follower follower;

    AutoAimNoOffsets autoAim;



@Override
public void init(){

    robot.Map(hardwareMap);

    follower = Constants.create(hardwareMap);

    telemetry.update();

    robot.DriveRightFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    robot.DriveRightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    robot.DriveLeftBack.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    robot.DriveLeftBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    robot.DriveRightBack.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    robot.DriveRightBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    robot.DriveLeftFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    robot.DriveLeftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    robot.intake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    robot.intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

    autoAim = new AutoAimNoOffsets(robot);
}

@Override
public void start(){
    if(OpModeStorage.autonomousEndPose != null) {
        follower.setPose(OpModeStorage.autonomousEndPose);
    }
    else{
        follower.setPose(new Pose(8.5, 8.75, Math.toRadians(0)));
    }
    follower.update();
    timer.reset();
}

@Override
public void loop() {
    //Driving
//    DrivePowers powers = ManualDrive.fieldCentric(
//            -gamepad1.left_stick_y,
//            -gamepad1.left_stick_x,
//            -gamepad1.right_stick_x,
//            follower.pose().heading()
//    ); //Field Centric Drive
//  ManualDrive.driveOrHold(follower,powers); //Holding Field centric
    ManualDrive.driveOrHold(
            follower,
            -gamepad1.left_stick_y,
            -gamepad1.left_stick_x,
            -gamepad1.right_stick_x
    ); //Robot Centric Drive
    follower.update();

    Pose robotPose = follower.pose(); // returns a Pose object
    telemetry.addData("Robot X", robotPose.x());
    telemetry.addData("Robot Y", robotPose.y());
    telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));


//    if (gamepad2.left_trigger > 0.2) {
//        robot.gate.setPosition(0.2);
//        robot.IntakeTransfer.setPower(0.85);
//    } else {
//        robot.gate.setPosition(0);
//        if (gamepad1.right_trigger > 0.2) {
//            robot.IntakeTransfer.setPower(0.98);
//        } else if (gamepad1.right_bumper) {
//            robot.IntakeTransfer.setPower(-0.98);
//        } else {
//            robot.IntakeTransfer.setPower(0);
//        }
//    } //Old Robot


    if (gamepad2.right_trigger > 0.3) { //Shoot
        shootBangBang(regressionVelocity);
    } else {
        robot.shooter.setPower(0);
    }

    if (gamepad2.dpad_down) {
        robot.transfer.setPower(0.98);
    } else if (gamepad2.dpad_left) {
        robot.transfer.setPower(-0.98);
    }

    if (gamepad2.a) { //Kick Up
        robot.kicker.setPower(-0.98);
    } else if (gamepad2.b){
        robot.kicker.setPower(0.98);
    } else {
        robot.kicker.setPower(0);
    }

    if (gamepad1.left_trigger > 0.2) { //Intake
        robot.intake.setPower(0.98);
        robot.transfer.setPower(-0.98);
    }else if (gamepad1.left_bumper) {
        robot.intake.setPower(-0.98);
        robot.transfer.setPower(0.98);
    } else {
        robot.transfer.setPower(0);
        robot.intake.setPower(0);
    }






    if(gamepad2.dpadUpWasPressed()){
        regressionVelocity +=10;
    }
    else if(gamepad2.dpadRightWasPressed()){
        regressionVelocity-=10;
    }

//    if (gamepad2.right_trigger > 0.3) {
//        shootBangBang(regressionVelocity);
//    }
//    else{
//        robot.leftShooter.setPower(0);
//        robot.rightShooter.setPower(0);
//    } //Old Robot

//    if(gamepad1.aWasPressed()){
//        manualMode = !manualMode;
//    } //Turret

//    if(gamepad1.bWasPressed()){
//        turretCooked = true;
//    } //Old Robot

//    if(!manualMode) {
//        turretTargetPosition = autoAim.TurretAim(robotPose.x(), robotPose.y(), Math.toDegrees(robotPose.heading()), true);
//    }
//    else{
//        turretTargetPosition = 0;
//    } //Turret

//    if (gamepad1.dpadDownWasPressed()) {
//        Pose cornerPose = new Pose(8.5, 8.75, Math.toRadians(-90));
//        follower.setPose(cornerPose);
//    } //Reset Odometry
//
//    if (gamepad1.dpadUpWasPressed()) {
//        Pose cornerPose = new Pose(8.5, 133.25, Math.toRadians(90));
//        follower.setPose(cornerPose);
//    } //Reset Odometry


    turretError = turretTargetPosition - (robot.intake.getCurrentPosition());
    //setTurretPower(turretError,turretLastError);

    telemetry.addData("Current Velocity", "%.2f", robot.shooter.getVelocity());
    telemetry.addData("TargetVelocity", "%d", regressionVelocity);

    //robot.Turret.setTargetPosition(0); //Turret

    turretLastError = turretError;

    timer.reset();
    int correctedTurretPose = robot.intake.getCurrentPosition();
    telemetry.addData("Target Position", "%d", turretTargetPosition);
    telemetry.addData("Current Position", "%d", correctedTurretPose);
    telemetry.update();

}

    public void setTurretPower(double error, double lastError){
//        /*if(Math.abs(error) > turretTolerance){*/
        double dt = Math.max(timer.seconds(), 1e-4);
        //robot.leftturret.setPosition((turretP * error) + (turretD * ((error-lastError)/dt)));
        double turretPower = (turretP * error) + (turretD * ((error-lastError)/dt));
        turretPower = clip(turretPower, -1.0, 1.0);
        robot.leftturret.setPower(turretPower);
    }

    public void setShooterPower(double goalVelocity){
        double shooterError = goalVelocity - robot.shooter.getVelocity();
        robot.shooter.setPower((shooterkV * goalVelocity) + (shooterP * shooterError) + shooterkS);

    }
    public void shootBangBang(double goalVelocity){
        if(Math.abs(robot.shooter.getVelocity() - goalVelocity) < 20){
            robot.shooter.setPower((shooterkV * goalVelocity) + shooterkS);
        }
        else if(robot.shooter.getVelocity() < goalVelocity){
            robot.shooter.setPower(1);
        }else{
            robot.shooter.setPower(0);
        }
    }
}
