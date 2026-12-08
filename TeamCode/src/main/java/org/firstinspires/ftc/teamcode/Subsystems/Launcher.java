package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Launcher {
    private static DcMotorEx launcherMotor;
    private static DcMotor transferMotor;

    static double F = GlobalVars.F;
    static double P = GlobalVars.P;
    static double power;

    public static double distance = 1;

    public static void init(HardwareMap hardwareMap) {
        launcherMotor = hardwareMap.get(DcMotorEx.class, "launcher1");
        launcherMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcherMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        launcherMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
    }

    public static void run_launcher() {
        if (launcherMotor.getPower() > .1 || launcherMotor.getPower() < -.1) {
            launcherMotor.setVelocity(0);
        } else {

            //double distance = Math.sqrt(Math.pow((GlobalVars.position.x() - 57), 2) + Math.pow((GlobalVars.position.y() - 57), 2));
            //launcherMotor.setVelocity(distance * GlobalVars.m + GlobalVars.b);

            //remove line or comment it for lin reg
            launcherMotor.setVelocity(GlobalVars.velo);
        }
    }

    public static void launcher_on() {
        launcherMotor.setVelocity(GlobalVars.velo);
    }

    public static void launcher_off() {
        launcherMotor.setVelocity(0);
    }

    public static void update_lin_reg() {

            power = (GlobalVars.distance_to_goal * GlobalVars.m + GlobalVars.b);
            if (power > 16000) {
                power = 1600;
            } else if (power < 1475) {
                power = 1475;
            }

            launcherMotor.setVelocity(power);

            GlobalVars.lin_velo = (power);


    }

    public static void update_static() {
        launcherMotor.setVelocity(GlobalVars.velo);
    }

    public static double get_velo() {
        return launcherMotor.getVelocity();
    }
}
