package org.firstinspires.ftc.teamcode.Autos;

//import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Subsystems.FlowerArm;
import org.firstinspires.ftc.teamcode.Subsystems.GlobalVars;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Launcher;
import org.firstinspires.ftc.teamcode.Subsystems.Limelight;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import javax.microedition.khronos.opengles.GL;

@Autonomous
public class AutoUp extends OpMode {

    private Follower follower;

    private int pathState = 0;
    private ElapsedTime pathTimer;

    public static final PoseFactory p = PoseFactory.degrees();
    public final Pose start = Paths.StartUp;


    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0: //goes to shoot preloads
                follower.follow(Paths.UpStartShoot());
                Intake.intake_on();
                Launcher.launcher_on();
                setPathState(1);
                break;
            case 1: //shoots preloads
                if (!follower.isBusy()) {
                    if (pathTimer.seconds() > 3) {
                        Transfer.transfer_on();
                        setPathState(2);
                    }
                }
                break;
            case 2: //goes to prepare to pick up garden
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    Intake.intake_off();
                    follower.follow(Paths.UpShootPickup());
                    setPathState(3);
                }
                break;
            case 3: //moves into garden
                if (!follower.isBusy()) {
                    follower.follow(Paths.UpPickup());
                    Intake.intake_on();
                    setPathState(4);
                }
                break;
            case 4: //moves to shoot garden on up goal
                if (pathTimer.seconds() > GlobalVars.garden_intake) {
                    follower.follow(Paths.UpPickupShoot());
                    setPathState(5);
                }
                break;
            case 5: //shoots on up goal
                if (!follower.isBusy()) {
                    Transfer.transfer_on();
                    setPathState(6);
                }
                break;
            case 6: //goes to flower
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    follower.follow(Paths.UpShootFlower());
                    FlowerArm.flowerServoDown();
                    setPathState(70);
                }
                break;
            case 70:
                if (!follower.isBusy()) {
                    follower.follow(Paths.UpFlowerControl());
                    setPathState(7);
                }
            case 7: //waits at flower
                if (!follower.isBusy() || pathTimer.seconds() > 1.5) {
                    setPathState(8);
                }
                break;
            case 8: //waits at flower
                if (pathTimer.seconds() > GlobalVars.flower_intake) {
                    follower.follow(Paths.UpFlowerHive());
                    setPathState(9);
                }
                break;
            case 9: //puts up servo
                if (follower.completion() > .4) {
                    Intake.intake_off();
                    FlowerArm.flowerServoUp();
                    setPathState(11);
                }
                break;
            case 11: //goes through hive
                if (!follower.isBusy()) {
                    follower.follow(Paths.HiveUpDown());
                    setPathState(12);
                }
                break;
            case 12: //goes to shoot on down goal
                if (!follower.isBusy()) {
                    follower.follow(Paths.HiveDownShoot());
                    setPathState(13);
                }
                break;
            case 13: //waits
                if (!follower.isBusy()) {
                    setPathState(14);
                }
                break;
            case 14: //shoots on down goal
                if (pathTimer.seconds() > GlobalVars.wait_at_goal) {
                    Intake.intake_on();
                    Transfer.transfer_on();
                    setPathState(15);
                }
                break;
            case 15: //turns off shooter
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    Intake.intake_off();
                    Launcher.launcher_off();
                    follower.follow(Paths.DownParkUp());
                    setPathState(16);
                }
                break;
            case 16: //park
                if (!follower.isBusy()) {
                    follower.follow(Paths.DownParkUpControl());
                    setPathState(-1);
                }
                break;
        }
    }

    public void setPathState(int pState) {
        pathState = pState;
        pathTimer.reset();
    }


    @Override
    public void init() {
        FlowerArm.init(hardwareMap);
        Limelight.init(hardwareMap);
        Intake.init(hardwareMap);
        Launcher.init(hardwareMap);
        Transfer.init(hardwareMap);
        pathTimer = new ElapsedTime();
        pathTimer.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(Paths.StartUp);
        follower.update();
        setPathState(0);
    }

    @Override
    public void loop() {
        follower.update();
        autonomousPathUpdate();

        telemetry.addData("path state", pathState);
        telemetry.addData("time", pathTimer.seconds());
        telemetry.update();
    }


}