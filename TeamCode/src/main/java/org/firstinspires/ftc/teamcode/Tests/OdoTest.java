package org.firstinspires.ftc.teamcode.Tests;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp
public class OdoTest extends OpMode {

    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(8.5, 7.5, 90);

    private Follower follower;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
    }

    @Override
    public void loop() {
        follower.update();
        telemetry.addData("x", follower.pose().x());
        telemetry.addData("y", follower.pose().y());
        telemetry.addData("r", Math.toDegrees(follower.pose().heading()));
    }
}
