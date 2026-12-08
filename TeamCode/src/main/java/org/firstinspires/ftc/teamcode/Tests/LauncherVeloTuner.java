package org.firstinspires.ftc.teamcode.Tests;

import static java.lang.Math.abs;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.Subsystems.GlobalVars;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp
public class LauncherVeloTuner extends OpMode {

    public DcMotorEx launcherMotor;
    public DcMotorEx launcherMotor2;
    public DcMotor intakeMotor;
    public DcMotor transferMotor;
    public double curTarVelo = 300;
    double ManTarVelo = curTarVelo;

    double F = GlobalVars.F;
    double P = GlobalVars.P;
    
    double m = GlobalVars.m;
    double b = GlobalVars.b;
    boolean LinReg = false;

    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(8.5, 7.5, 90);


    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();

        launcherMotor = hardwareMap.get(DcMotorEx.class, "launcher1");
        launcherMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcherMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        launcherMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        launcherMotor2 = hardwareMap.get(DcMotorEx.class, "launcher2");
        launcherMotor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcherMotor2.setDirection(DcMotorSimple.Direction.REVERSE);

        launcherMotor2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        intakeMotor = hardwareMap.get(DcMotor.class, "intake");
        intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        transferMotor = hardwareMap.get(DcMotorEx.class, "transfer");
        transferMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        transferMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    @Override
    public void loop() {
        follower.update();

        intakeMotor.setPower(1);

        if(gamepad1.rightBumperWasPressed()) {
            LinReg = !LinReg;
        }

        double distance = Math.sqrt(Math.pow((follower.pose().x() - 57), 2) + Math.pow((follower.pose().y() - 57), 2));

        if (LinReg) {
            if (gamepad1.aWasPressed()) {
                m += 1;
            } else if (gamepad1.bWasPressed()) {
                m -= 1;
            } else if (gamepad1.xWasPressed()) {
                b += 1;
            } else if (gamepad1.yWasPressed()) {
                b -= 1;
            }

            curTarVelo = distance * m + b;
            
        } else {
            if (gamepad1.aWasPressed()) {
                ManTarVelo += 100;
            } else if (gamepad1.bWasPressed()) {
                ManTarVelo -= 100;
            } else if (gamepad1.xWasPressed()) {
                ManTarVelo += 10;
            } else if (gamepad1.yWasPressed()) {
                ManTarVelo -= 10;
            }
            curTarVelo = ManTarVelo;
        }

        if (gamepad1.leftBumperWasPressed()) {
            transferMotor.setPower(1);
        }
        if (gamepad1.leftBumperWasReleased()) {
            transferMotor.setPower(0);
        }

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        launcherMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        launcherMotor2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        launcherMotor.setVelocity(curTarVelo);
        launcherMotor2.setVelocity(curTarVelo);

        telemetry.addData("cur velo", launcherMotor.getVelocity())
                .addData("tar velo", curTarVelo)
                .addData("dis", distance);
        telemetry.update();


    }
}
