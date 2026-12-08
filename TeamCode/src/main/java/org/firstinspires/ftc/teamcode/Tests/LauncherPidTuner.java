package org.firstinspires.ftc.teamcode.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.Subsystems.GlobalVars;

@TeleOp
public class LauncherPidTuner extends OpMode {

    public DcMotorEx launcherMotor;
    public DcMotorEx launcherMotor2;
    public double high_velo = 1500;
    public double low_velo = 900;

    public double curTarVelo = low_velo;

    double F = GlobalVars.F;
    double P = GlobalVars.P;
    double current_step = 1;


    @Override
    public void init() {
        launcherMotor = hardwareMap.get(DcMotorEx.class, "launcher1");
        launcherMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcherMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        launcherMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        launcherMotor2 = hardwareMap.get(DcMotorEx.class, "launcher2");
        launcherMotor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcherMotor2.setDirection(DcMotorSimple.Direction.REVERSE);

        launcherMotor2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
    }

    @Override
    public void loop() {
        if (gamepad1.dpadUpWasPressed()) {
            curTarVelo = high_velo;
        } else if (gamepad1.dpadDownWasPressed()) {
            curTarVelo = low_velo;
        }

        if (gamepad1.aWasPressed()) {
            P += current_step;
        }
        if (gamepad1.bWasPressed()) {
            P -= current_step;
        }
        if (gamepad1.xWasPressed()) {
            F += current_step;
        }
        if (gamepad1.yWasPressed()) {
            F -= current_step;
        }

        if (gamepad1.dpadLeftWasPressed()) {
            current_step /= 10;
        } else if (gamepad1.dpadRightWasPressed()) {
            current_step *= 10;
        }

        /*if (gamepad1.dpadLeftWasPressed()) {
            high_velo += 100;
        } else if (gamepad1.dpadRightWasPressed()) {
            high_velo -= 100;
        } */

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        launcherMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        launcherMotor2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        launcherMotor.setVelocity(curTarVelo);
        launcherMotor2.setVelocity(curTarVelo);

        double curVelo = launcherMotor.getVelocity();
        double error = curTarVelo - curVelo;

        telemetry.addData("P", P);
        telemetry.addData("F", F);
        telemetry.addData("step", current_step);
        telemetry.addData("error", error);
        telemetry.addData("target", curTarVelo);
        telemetry.addData("velo", launcherMotor.getVelocity());
        telemetry.update();

    }
}
