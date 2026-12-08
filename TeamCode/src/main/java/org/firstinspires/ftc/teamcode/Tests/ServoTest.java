package org.firstinspires.ftc.teamcode.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class ServoTest extends OpMode {

    static Servo flowerServo;
    public double pos = .5;

    @Override
    public void init() {
        flowerServo = hardwareMap.get(Servo.class, "flower");

        flowerServo.setPosition(.5);
    }

    @Override
    public void loop() {
        if (gamepad1.aWasPressed()) {
            pos += .01;
        }
        if (gamepad1.bWasPressed()) {
            pos -= .01;
        }

        telemetry.addData("pos", pos);
        telemetry.update();

        if (gamepad1.dpadUpWasPressed()) {
            flowerServo.setPosition(pos);
        }
    }
}
