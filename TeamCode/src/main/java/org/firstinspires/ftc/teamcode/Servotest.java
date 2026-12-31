package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name="Servotest", group= "Opmode")

public class Servotest extends OpMode {

    Team4602HM2027 robot = new Team4602HM2027();

    @Override
    public void init(){
        robot.Map(hardwareMap);

    }



    @Override
    public void loop(){

        if(gamepad1.a){
            robot.flowerRampRight.setPosition(0);
        }
        else if(gamepad1.b){
            robot.flowerRampRight.setPosition(0.2);
        }
        else if(gamepad1.y){
            robot.flowerRampRight.setPosition(0.4);
        }
        else if(gamepad1.x){
            robot.flowerRampRight.setPosition(0.6);
        }
        else if(gamepad1.dpad_up){
            robot.flowerRampRight.setPosition(0.8);
        }
        else if(gamepad1.right_trigger > 0.3){
            robot.flowerRampRight.setPosition(1);
        }

        if(gamepad2.a){
            robot.flowerRampLeft.setPosition(0);
        }
        else if(gamepad2.b){
            robot.flowerRampLeft.setPosition(0.2);
        }
        else if(gamepad2.y){
            robot.flowerRampLeft.setPosition(0.4);
        }
        else if(gamepad2.x){
            robot.flowerRampLeft.setPosition(0.6);
        }
        else if(gamepad2.dpad_up){
            robot.flowerRampLeft.setPosition(0.8);
        }
        else if(gamepad2.right_trigger > 0.3){
            robot.flowerRampLeft.setPosition(1);
        }

    }

}
