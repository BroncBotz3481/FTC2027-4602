 
 package org.firstinspires.ftc.teamcode;
 
 import com.pedropathing.math.Pose;
 import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
 import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
 import com.qualcomm.robotcore.hardware.DcMotor;
 import com.qualcomm.robotcore.hardware.DcMotorEx;
 import com.qualcomm.robotcore.hardware.PIDFCoefficients;
 import com.qualcomm.robotcore.util.ElapsedTime;
 
 import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
 import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
 import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
 
 
 @TeleOp (name = "Team4602TeleOp2026", group = "4602")
 public class Team4602TeleOp2027 extends LinearOpMode {

 
     Team4602HM2027 robot = new Team4602HM2027();



     double turretD = 0.00005;
 
     double turretP = 0.00088;
 
     int turretTargetPosition = 0;
 
     double turretLastError = 0;
 
     double turretError = 0;
 
     int turretTolerance = 3;

     double shooterkS = 0.090010;

     double shooterkV = 0.000351;
     double shooterP = 0.001450;

     double kickerV = 0.00033;

     double transferS = 0.065;
     double transferV = 0.00035;
     double transferP = 0.0004;
     int regressionVelocity = 1020;
 
     boolean manualMode = true;
 
     ElapsedTime timer = new ElapsedTime();
 
 
 
     public void runOpMode() {
 
         robot.Map(hardwareMap);
 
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
 
 
         waitForStart();
 
 
         timer.reset();
         robot.pinpoint.setPosition(new Pose2D(DistanceUnit.INCH,8.5, 8.75, AngleUnit.DEGREES,-90));
 
         boolean isHub1 = true;
 
         boolean isRed = true;
 
         AutoAimNoOffsets autoAim = new AutoAimNoOffsets(robot);
 
         while (opModeIsActive()) {

             robot.pinpoint.update();
 
             double xPos = robot.pinpoint.getPosX(DistanceUnit.INCH);
             double yPos = robot.pinpoint.getPosY(DistanceUnit.INCH);
             double heading = robot.pinpoint.getHeading(AngleUnit.DEGREES);
 
             telemetry.addData("Pos", "(" + xPos + ", " + yPos + ")");
             telemetry.addData("Heading", "%.1f", heading);
 
 
             double y = gamepad1.left_stick_y;
             double x = -gamepad1.left_stick_x * 1.1;
             double rx = -gamepad1.right_stick_x;
 
 
             double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.5);
             double frontLeftPower = (y + x + rx);
             double backLeftPower = (y - x + rx) ;
             double frontRightPower = (y - x - rx);
             double backRightPower = (y + x - rx);
 
 
             robot.DriveLeftFront.setPower(frontLeftPower);
             robot.DriveLeftBack.setPower(backLeftPower);
             robot.DriveRightFront.setPower(frontRightPower);
             robot.DriveRightBack.setPower(backRightPower);

             if(gamepad1.right_trigger > 0.3){
                 robot.intake.setPower(0.95);
             }else if(gamepad1.left_trigger>0.3){
                 robot.intake.setPower(-1);
             }
             else{
                 robot.intake.setPower(0);
             }

             if(gamepad2.left_trigger>0.3){
                 robot.kicker.setPower(0.6);
             }
             else if(gamepad2.left_bumper || gamepad1.right_trigger > 0.3){
                 robot.kicker.setPower(-1);
             }
             else{
                 robot.kicker.setPower(0);
             }

             if (gamepad2.left_trigger > 0.3 || gamepad1.right_trigger > 0.3) {
                 robot.transfer.setPower(0.6);
             } else if (gamepad2.left_bumper || gamepad1.left_trigger > 0.3) {
                 robot.transfer.setPower(-1);
             } else {
                 robot.transfer.setPower(0);
             }

             if(gamepad2.right_trigger > 0.3){
                 setShooterPower(regressionVelocity);
             }
             else{
                 robot.shooter.setPower(0);
             }


 

 
             if(gamepad2.dpadRightWasPressed()){
                 regressionVelocity +=5;
             }
             else if(gamepad2.dpadLeftWasPressed()){
                 regressionVelocity-=5;
             }
 
 
             if(gamepad2.dpadDownWasPressed()){
                 robot.pinpoint.setPosition(new Pose2D(DistanceUnit.INCH,8.375,8.25,AngleUnit.DEGREES ,-90));
             }
             if(gamepad2.dpadUpWasPressed()){
                 robot.pinpoint.setPosition(new Pose2D(DistanceUnit.INCH,8.375,135.5,AngleUnit.DEGREES ,90));
             }
 
             if(gamepad1.aWasPressed()){
                 manualMode = !manualMode;
             }
 
 
             if(!manualMode) {
                 turretTargetPosition = autoAim.TurretAim(xPos, yPos, heading, isRed);
             }
             else{
                 turretTargetPosition = 0;
             }
 
             turretError = (turretTargetPosition - (robot.intake.getCurrentPosition()))/3.0;
             setTurretPower(turretError,turretLastError);
 
             telemetry.addData("Current Velocity", "%.2f", robot.shooter.getVelocity());
             telemetry.addData("TargetVelocity", "%d", regressionVelocity);
 
             turretLastError = turretError;
 
             timer.reset();
             int correctedTurretPose = robot.intake.getCurrentPosition();
             telemetry.addData("Target Position", "%d", turretTargetPosition);
             telemetry.addData("Current Position", "%d", correctedTurretPose);
             telemetry.update();
 
         }
 
     }
 
     public void setTurretPower(double error, double lastError){
         /*if(Math.abs(error) > turretTolerance){*/
             double dt = Math.max(timer.seconds(), 1e-4);
             robot.rightTurret.setPower((turretP * error) + (turretD * ((error-lastError)/dt)));
             robot.leftTurret.setPower((turretP * error) + (turretD * ((error-lastError)/dt)));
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
