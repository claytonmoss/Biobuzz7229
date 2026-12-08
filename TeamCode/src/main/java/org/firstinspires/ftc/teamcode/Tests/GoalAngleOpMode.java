package org.firstinspires.ftc.teamcode.Tests;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;

/**
 * Pedro Pathing 3.x
 * Shows how far the robot must turn to face the goal at (57, 57).
 * Positive = turn counterclockwise (left), negative = turn clockwise (right).
 * Drive the robot around with the sticks and watch the turn angle update.
 */
@TeleOp(name = "Goal Angle", group = "Test")
public class GoalAngleOpMode extends OpMode {

    // Goal position in Pedro coordinates (inches)
    private static final double GOAL_X = 57;
    private static final double GOAL_Y = 57;

    // Change this to wherever your robot actually starts (x, y, heading in degrees)
    private final PoseFactory p = PoseFactory.degrees();
    private final Pose startPose = p.of(8.25, 8.25, 0);

    private Follower follower;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
    }

    @Override
    public void loop() {
        // Robot-centric driving so you can move the robot and watch the angle change
        follower.manual(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x
        );

        // Keeps localization updated
        follower.update();

        Pose pose = follower.pose(); // inches and radians

        // Field angle pointing from the robot to the goal (radians)
        double angleToGoal = Math.atan2(GOAL_Y - pose.y(), GOAL_X - pose.x());

        // How far to turn from the current heading, wrapped to [-180, 180]
        double turnRad = normalizeAngle(angleToGoal - pose.heading());
        double turnDeg = Math.toDegrees(turnRad);

        double distance = Math.hypot(GOAL_X - pose.x(), GOAL_Y - pose.y());

        telemetry.addData("Robot X", "%.2f", pose.x());
        telemetry.addData("Robot Y", "%.2f", pose.y());
        telemetry.addData("Robot Heading (deg)", "%.2f", Math.toDegrees(pose.heading()));
        telemetry.addData("Angle to Goal (field, deg)", "%.2f", Math.toDegrees(angleToGoal));
        telemetry.addData("TURN ANGLE (deg)", "%.2f", turnDeg);
        telemetry.addData("Direction", turnDeg > 0 ? "Left (CCW)" : "Right (CW)");
        telemetry.addData("Distance to Goal (in)", "%.2f", distance);
        telemetry.update();
    }

    /** Wraps an angle in radians into the range [-PI, PI]. */
    private static double normalizeAngle(double angle) {
        while (angle > Math.PI) angle -= 2 * Math.PI;
        while (angle < -Math.PI) angle += 2 * Math.PI;
        return angle;
    }
}
