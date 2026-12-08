package org.firstinspires.ftc.teamcode.Subsystems;


import static java.lang.Math.abs;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {

    private static DcMotor intakeMotor;
    public static boolean launching = false;

    public static void init(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotor.class, "intake");
        intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public static void run_intake(boolean change) {
        if (change) {
            if (abs(intakeMotor.getPower()) > .1) {
                intakeMotor.setPower(0);
            } else {
                intakeMotor.setPower(GlobalVars.intake_speed);
            }
        }
    }
    public static void intake_off() {
        intakeMotor.setPower(0);
    }

    public static void intake_on() {
        intakeMotor.setPower(GlobalVars.intake_speed);
    }

    public static void reverse_intake() {
        if (intakeMotor.getPower() >= 0){
            intakeMotor.setPower(-.2);
        } else {
            intakeMotor.setPower(intakeMotor.getPower() - .2);
        }

    }


}
