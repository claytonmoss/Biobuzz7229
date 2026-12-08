package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerArm {

    private static Servo flowerServo;
    public static boolean launching = false;

    public static void init(HardwareMap hardwareMap) {
        flowerServo = hardwareMap.get(Servo.class, "flower");
        flowerServo.setPosition(.76);
    }

    public static void flowerServoDown() {
        flowerServo.setPosition(.26);
    }

    public static void flowerServoHold() {
        flowerServo.setPosition(.36);
    }

    public static void flowerServoUp() {
        flowerServo.setPosition(.76);
    }
}
