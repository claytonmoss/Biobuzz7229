package org.firstinspires.ftc.teamcode.TeleOp;

import static java.lang.Math.toDegrees;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.FlowerArm;
import org.firstinspires.ftc.teamcode.Subsystems.GlobalVars;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Launcher;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.Subsystems.Distance;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.Autos.Paths;

@TeleOp
public class FieldCentric extends OpMode {

    private Follower follower;


    private boolean lock_rotation = false;

    public static PoseFactory p = PoseFactory.degrees();
    public static boolean lin_reg = true;

    public static double move_res = 1.0;


    @Override
    public void init() {
        GlobalVars.velo = GlobalVars.high_velo;
        GlobalVars.transfer_power = 1.0;
        follower = Constants.create(hardwareMap);
        follower.setPose(Paths.ParkUp);
        FlowerArm.init(hardwareMap);
        Intake.init(hardwareMap);
        Launcher.init(hardwareMap);
        Transfer.init(hardwareMap);
    }

    @Override
    public void start() {
        //Launcher.run_launcher();
    }

    @Override
    public void loop() {
        GlobalVars.position = follower.pose();
        GlobalVars.distance_to_goal = Distance.calculate_distance();
        //Launcher.update_launcher();



        DrivePowers powers;
        if (lock_rotation) {
            powers = ManualDrive.fieldCentric(
                    -gamepad1.left_stick_y / 1.5 / move_res,
                    -gamepad1.left_stick_x / 1.5 / move_res,
                    Turret.get_power(),
                    follower.pose().heading()
            );
        } else {
            powers = ManualDrive.fieldCentric(
                    -gamepad1.left_stick_y / 1.5 / move_res,
                    -gamepad1.left_stick_x / 1.5 / move_res,
                    -gamepad1.right_stick_x / 1.3 / move_res,
                    follower.pose().heading()
            );
        }


        follower.manual(powers);
        follower.update();
        Pose robotPose = follower.pose(); // returns a Pose object
        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));
        telemetry.addData("global", GlobalVars.position);
        telemetry.addData("velo", GlobalVars.velo);
        telemetry.addData("cur velo", Launcher.get_velo());
        telemetry.addData("distance", GlobalVars.distance_to_goal);
        telemetry.addData("goal dis x", GlobalVars.goal_x);
        telemetry.addData("goal dis y", GlobalVars.goal_y);
        telemetry.addData("turret power", Turret.get_power());
        telemetry.addData("lock rotation", lock_rotation);
        telemetry.addData("rotation", toDegrees(Turret.power));
        telemetry.addData("lin velo", GlobalVars.lin_velo);
        telemetry.addData("lin reg", lin_reg);
        telemetry.update();


        lock_rotation = gamepad1.left_bumper;

        if (gamepad1.dpadRightWasPressed()) {
            lin_reg = false;
        } else if (gamepad1.dpadLeftWasReleased()) {
            lin_reg = true;
        }

        if (lin_reg) {
            Launcher.update_lin_reg();
        } else {
            Launcher.update_static();
        }

        if (gamepad1.dpadUpWasPressed()) {
            follower.setPose(Paths.ParkUp);
            follower.update();
        } else if (gamepad1.dpadDownWasReleased()) {
            follower.setPose(Paths.ParkDown);
            follower.update();
        }


        if (gamepad1.rightBumperWasPressed()) {
            Transfer.transfer_on();
            move_res = 10.0;
            Intake.launching = true;
            Intake.run_intake(false);

        }
        if (gamepad1.rightBumperWasReleased()) {
            Transfer.transfer_off();
            move_res = 1;
            Intake.launching = false;
            Intake.run_intake(false);
        }
        if (gamepad1.leftBumperWasPressed()) {
            lock_rotation = !lock_rotation;
        }


        if (gamepad1.xWasPressed()) {
            Intake.run_intake(true);
        }

        if (gamepad1.bWasPressed()) {
            Intake.reverse_intake();
        }

        if (gamepad1.yWasPressed()) {
            Launcher.run_launcher();
        }

        if (gamepad1.rightTriggerWasPressed()) {
            FlowerArm.flowerServoDown();
        } else if (gamepad1.rightTriggerWasReleased()) {
            FlowerArm.flowerServoUp();
        }



        if (gamepad2.aWasPressed()) {
            follower.setPose(p.of(8.5, 7.5, 90));
        }
        if (gamepad2.bWasPressed()) {
            follower.setPose(p.of(8.5, 131.5, 90));
        }

        if (gamepad2.dpadUpWasPressed()) {
            GlobalVars.b += 5;
            Launcher.update_lin_reg();
        } else if (gamepad2.dpadDownWasPressed()) {
            GlobalVars.b -= 5;
            Launcher.update_lin_reg();
        }
        Launcher.update_lin_reg();

        if (gamepad2.dpadRightWasPressed()) {
            follower.setPose(Paths.ParkUp);
        } else if (gamepad2.dpadLeftWasPressed()) {
            follower.setPose(Paths.ParkDown);
        }

        if (gamepad2.x) {
            GlobalVars.color = true;
        } else if (gamepad2.y) {
            GlobalVars.color = false;
        }


    }
}