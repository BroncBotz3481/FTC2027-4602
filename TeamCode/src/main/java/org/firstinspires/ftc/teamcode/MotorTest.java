
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;


@TeleOp (name = "MotorTest", group = "4602")
public class MotorTest extends LinearOpMode {


    Team4602HM2027 robot = new Team4602HM2027();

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



        waitForStart();


        timer.reset();

        while (opModeIsActive()) {


            telemetry.addData("Left Trigger: ", "Lower Transfer");
            telemetry.addData("Right Trigger: ", "Shooter");
            telemetry.addData("Left Bumper: ", "Upper Transfer");
            telemetry.addData("A: ", "Turret");



            double y = gamepad1.left_stick_y; // Remember, this is reversed!
            double x = -gamepad1.left_stick_x * 1.1; // Counteract imperfect strafing
            double rx = -gamepad1.right_stick_x;


            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.0);
            double frontLeftPower = (y + x + rx) / denominator;
            double backLeftPower = (y - x + rx) / denominator;
            double frontRightPower = (y - x - rx) / denominator;
            double backRightPower = (y + x - rx) / denominator;


            robot.DriveLeftFront.setPower(frontLeftPower);
            robot.DriveLeftBack.setPower(backLeftPower);
            robot.DriveRightFront.setPower(frontRightPower);
            robot.DriveRightBack.setPower(backRightPower);

            if (gamepad1.left_trigger > 0.2) {
                robot.intake.setPower(0.95);
                robot.transfer.setPower(-1);
                //robot.kicker.setPower(1);
            } else {
                robot.intake.setPower(0);
                robot.transfer.setPower(0);
                //robot.kicker.setPower(0);
            }

            if (gamepad1.right_trigger > 0.3) {
                robot.shooter.setPower(-0.55);

                //robot.kicker.setPower(-1);
            }
            else{
                robot.shooter.setPower(0);
                //robot.kicker.setPower(0);
            }
//
//            if(gamepad1.left_bumper){
//                robot.kicker.setPower(1);
//            }
//            else {
//                robot.kicker.setPower(0);
//            }

            if (gamepad1.right_bumper){
                robot.kicker.setPower(-1);
            } else {
                robot.kicker.setPower(0);
            }

            if (gamepad1.a){
                robot.kicker.setPower(1);
            } else {
                robot.kicker.setPower(0);
            }

            if (gamepad1.bWasPressed()){
                if (robot.flowerrampright.getPosition() == 1) {
                    robot.flowerrampright.setPosition(0.5);
                }
                if (robot.flowerrampright.getPosition() == 0.5) {
                    robot.flowerrampright.setPosition(1);
                }
            }
            if (gamepad1.left_bumper){
                robot.intake.setPower(-0.95);
                robot.transfer.setPower(1);
                robot.kicker.setPower(1);
            } else {
                robot.intake.setPower(0);
                robot.transfer.setPower(0);
                robot.kicker.setPower(0);
            }

        }

    }
}
