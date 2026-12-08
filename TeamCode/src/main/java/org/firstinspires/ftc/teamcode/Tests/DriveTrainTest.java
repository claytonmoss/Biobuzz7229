package org.firstinspires.ftc.teamcode.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

//@TeleOp
public class DriveTrainTest extends OpMode {

    double direction = 50;
    boolean side = true;



    @Override
    public void init() {

    }

    @Override
    public void loop() {
        DcMotor FL = hardwareMap.get(DcMotor.class, "front_left");
        DcMotor FR = hardwareMap.get(DcMotor.class, "front_right");
        DcMotor RL = hardwareMap.get(DcMotor.class, "rear_left");
        DcMotor RR = hardwareMap.get(DcMotor.class, "rear_right");
        if (side){
            direction -= 1;
            FL.setPower(-.3);
            FR.setPower(.3);
            RL.setPower(-.3);
            RR.setPower(.3);
        } else {
            direction += 1;
            FL.setPower(-.3);
            FR.setPower(.3);
            RL.setPower(-.3);
            RR.setPower(.3);
        }

        if (direction >= 1000){
            side = true;
        } else if (direction <= 0) {
            side = false;
        }

    }
}
