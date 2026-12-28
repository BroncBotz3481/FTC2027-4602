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
            robot.flowerrampright.setPosition(0);
        }
        else if(gamepad1.b){
            robot.flowerrampright.setPosition(0.2);
        }
        else if(gamepad1.y){
            robot.flowerrampright.setPosition(0.4);
        }
        else if(gamepad1.x){
            robot.flowerrampright.setPosition(0.6);
        }
        else if(gamepad1.dpad_up){
            robot.flowerrampright.setPosition(0.8);
        }
        else if(gamepad1.right_trigger > 0.3){
            robot.flowerrampright.setPosition(1);
        }

        if(gamepad2.a){
            robot.flowerrampleft.setPosition(0);
        }
        else if(gamepad2.b){
            robot.flowerrampleft.setPosition(0.2);
        }
        else if(gamepad2.y){
            robot.flowerrampleft.setPosition(0.4);
        }
        else if(gamepad2.x){
            robot.flowerrampleft.setPosition(0.6);
        }
        else if(gamepad2.dpad_up){
            robot.flowerrampleft.setPosition(0.8);
        }
        else if(gamepad2.right_trigger > 0.3){
            robot.flowerrampleft.setPosition(1);
        }

    }

}
