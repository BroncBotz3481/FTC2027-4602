package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Team4602HM2027 {
    public DcMotorEx DriveRightBack = null;
    public DcMotorEx DriveLeftBack = null;
    public DcMotorEx DriveLeftFront = null;
    public DcMotorEx DriveRightFront = null;
    public WebcamName camera = null;
    public DcMotorEx shooter = null;
    public AnalogInput DistanceSensor = null;
    public DcMotorEx transfer = null;
    public DcMotorEx kicker = null;
    public CRServo leftturret = null;
    public CRServo rightturret = null;
    public Servo flowerrampleft = null;
    public Servo flowerrampright = null;
    public GoBildaPinpointDriver pinpoint = null;
    public DcMotorEx intake = null;
    HardwareMap hwMap = null;

    public void Map(HardwareMap hardwareMap)
    {
        hwMap = hardwareMap;

        DriveLeftFront = hwMap.get(DcMotorEx.class,"DriveLeftFront");
        DriveRightFront = hwMap.get(DcMotorEx.class,"DriveRightFront");
        DriveLeftBack = hwMap.get(DcMotorEx.class,"DriveLeftBack");
        DriveRightBack = hwMap.get(DcMotorEx.class,"DriveRightBack");

        shooter = hwMap.get(DcMotorEx.class, "Shooter");
        intake = hwMap.get(DcMotorEx.class, "Intake");
        transfer = hwMap.get(DcMotorEx.class, "Transfer");
        kicker = hwMap.get(DcMotorEx.class, "Kicker");

        //camera = hwMap.get(WebcamName.class, "Webcam");
        //Lights = hwMap.get(RevBlinkinLedDriver.class,"Lights");
        // DistanceSensor = hardwareMap.get(AnalogInput.class, "DistanceSensor");

        leftturret = hwMap.get(CRServo.class, "leftturret");
        rightturret = hwMap.get(CRServo.class, "rightturret");
        flowerrampright = hwMap.get(Servo.class, "FlowerRampRight");
        flowerrampleft = hwMap.get(Servo.class, "FlowerRampLeft");

        pinpoint = hwMap.get(GoBildaPinpointDriver.class, "pinpoint");

        DriveLeftFront.setDirection(DcMotorEx.Direction.FORWARD);
        DriveLeftFront.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        DriveLeftFront.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        DriveLeftFront.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        /* If you are using encoders, set to RUN_USING_ENCODER.
         If you put RUN_USING_ENCODERS and there is no encoder value getting
         recieved then the motor power is set to 1.0 even if you put a different
         value */

        DriveRightFront.setDirection(DcMotorEx.Direction.REVERSE);
        DriveRightFront.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        DriveRightFront.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        DriveRightFront.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        DriveLeftBack.setDirection(DcMotorEx.Direction.FORWARD);
        DriveLeftBack.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        DriveLeftBack.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        DriveLeftBack.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        DriveRightBack.setDirection(DcMotorEx.Direction.REVERSE);
        DriveRightBack.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        DriveRightBack.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        DriveRightBack.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        shooter.setDirection(DcMotorEx.Direction.FORWARD);
        shooter.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        shooter.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        shooter.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        transfer.setDirection(DcMotorEx.Direction.REVERSE);
        transfer.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        intake.setDirection(DcMotorSimple.Direction.FORWARD);
        intake.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        pinpoint.setOffsets(6.060932189460814,-0.3171014785766602, DistanceUnit.INCH);
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.REVERSED,
                GoBildaPinpointDriver.EncoderDirection.REVERSED);

        flowerrampright.setDirection(Servo.Direction.REVERSE);
        flowerrampleft.setDirection(Servo.Direction.FORWARD);

        leftturret.setDirection(CRServo.Direction.FORWARD);
        rightturret.setDirection(CRServo.Direction.FORWARD);

        //Turret encoder is on the intake motor

    }
}
 