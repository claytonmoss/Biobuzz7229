package org.firstinspires.ftc.teamcode.Tests;


import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;


@TeleOp
public class FieldCentricTest extends OpMode {

    private Follower follower;

    public static PoseFactory p = PoseFactory.degrees();

    public static final Pose StartPose = p.of(0, 0, 90);

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(StartPose);
    }


    @Override
    public void loop() {
        DrivePowers powers;
        powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y / 1.5,
                -gamepad1.left_stick_x / 1.5,
                -gamepad1.right_stick_x / 1.3,
                follower.pose().heading()
        );
        follower.manual(powers);
        follower.update();


    }
}