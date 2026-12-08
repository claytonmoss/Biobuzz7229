package org.firstinspires.ftc.teamcode.Tests;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.Paths;
import org.firstinspires.ftc.teamcode.pedro.Constants;


@Autonomous
public class AutoTest extends OpMode {

    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(8.5, 8.5, 270);
    private final Pose controlPose = p.of(24, 24, 270);


    private Path park1() {return line(startPose, controlPose).linear(startPose, controlPose);}
    private Path park2() {
        return line(controlPose, Paths.ParkUp).linear(controlPose, Paths.ParkUp);
    }




    @Override
    public void init() {
        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
    }

    @Override
    public void start() {
        //run path example
        ///schedule(follow(follower, park()));

        //run sequence example
        ///schedule(autoRoutine());

        follower.follow(park1());
    }

    @Override
    public void loop() {
        follower.update();
        if (!follower.isBusy()) {
            follower.follow(park2());
        }

    }
}
