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

@Autonomous
public class AutoUpAll extends OpMode {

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
                    if (pathTimer.seconds() > GlobalVars.launcher_time) {
                        Transfer.transfer_on();
                        setPathState(6);
                    }
                }
                break;
            case 6: //goes to garden
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    follower.follow(Paths.UpShootPickup());
                    setPathState(700);
                }
                break;
            case 700:
                if (follower.completion() > .2) {
                    FlowerArm.flowerServoDown();
                    setPathState(70);
                }
                break;
            case 70:
                if (!follower.isBusy()) {
                    Intake.intake_on();
                    follower.follow(Paths.UpPickup());
                    setPathState(7);
                }
                break;
            case 7: //waits at garden
                if (!follower.isBusy() || pathTimer.seconds() > GlobalVars.flower_path_time) {//not flower
                    setPathState(8);
                }
                break;
            case 8: //waits at garden
                if (pathTimer.seconds() > GlobalVars.garden_intake) {
                    follower.follow(Paths.GardenHiveUp());
                    setPathState(9);
                }
                break;
            case 9: //puts up servo
                if (follower.completion() > .2) {
                    FlowerArm.flowerServoUp();
                    setPathState(11);
                }
                break;
            case 11: //move through hive
                if (!follower.isBusy()) {
                    follower.follow(Paths.HiveUpDown());
                    Intake.intake_off();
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
                    setPathState(300);
                }
                break;
            case 300: //moves to flower
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    follower.follow(Paths.DownShootFlower());
                    setPathState(30);
                }
                break;
            case 30: //goes into flower
                if (!follower.isBusy()) {
                    follower.follow(Paths.DownShootFlowerControl());
                    Intake.intake_on();
                    FlowerArm.flowerServoDown();
                    setPathState(40);
                }
                break;
            case 40:
                //waits
                if (!follower.isBusy() || pathTimer.seconds() > GlobalVars.flower_path_time) {
                    setPathState(50);
                }
                break;
            case 50:
                //continues waiting
                if (pathTimer.seconds() > GlobalVars.flower_intake) {
                    follower.follow(Paths.DownFlowerShootControl());
                    setPathState(60);
                }
                break;
            case 60:
                if (!follower.isBusy()) {
                    follower.follow(Paths.DownFlowerShoot());
                    FlowerArm.flowerServoUp();
                    setPathState(71);
                }
                break;
            case 71:
                if (!follower.isBusy()) {
                    setPathState(80);
                }
                break;
            case 80:
                if (pathTimer.seconds() > GlobalVars.wait_at_goal) {
                    Transfer.transfer_on();
                    setPathState(90);
                }
                break;
            case 90:
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    Intake.intake_off();
                    follower.follow(Paths.ShootDownHugHive());
                    setPathState(100);
                }
                break;
            case 100:
                if (!follower.isBusy()) {
                    follower.follow(Paths.DownHiveHugUpFlower());
                    FlowerArm.flowerServoDown();
                    setPathState(970);
                }
                break;
            /*case 110:
                if (!follower.isBusy()) {
                    follower.follow(Paths.UpHiveHugFlower());
                    FlowerArm.flowerServoDown();
                    setPathState(97);
                }
                break; */
            case 970:
                if (!follower.isBusy()) {
                    Intake.intake_on();
                    follower.follow(Paths.UpFlowerControl());
                    setPathState(97);
                }
                break;
            case 97: //waits at flower
                if (!follower.isBusy() || pathTimer.seconds() > GlobalVars.flower_path_time) {
                    setPathState(98);
                }
                break;
            case 98: //waits at flower
                if (pathTimer.seconds() > GlobalVars.flower_intake) {
                    follower.follow(Paths.FlowerUpShootDown());
                    setPathState(99);
                }
                break;
            case 99: //puts up servo
                if (follower.completion() > .2) {
                    FlowerArm.flowerServoUp();
                    setPathState(911);
                }
                break;
            case 911:
                if (!follower.isBusy()) {
                    Intake.intake_off();
                    setPathState(914);
                }
                break;
            case 914: //shoots on down goal
                if (pathTimer.seconds() > GlobalVars.wait_at_goal) {
                    Intake.intake_on();
                    Transfer.transfer_on();
                    setPathState(9300);
                }
                break;
            case 9300: //moves to flower
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    follower.follow(Paths.DownParkUp());
                    setPathState(931);
                }
                break;
            case 931:
                if (!follower.isBusy()) {
                    follower.follow(Paths.DownParkUpControl());
                    Launcher.launcher_off();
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