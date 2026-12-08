package org.firstinspires.ftc.teamcode.Autos;


import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.Subsystems.FlowerArm;
import org.firstinspires.ftc.teamcode.Subsystems.GlobalVars;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Launcher;
import org.firstinspires.ftc.teamcode.Subsystems.Limelight;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class AutoDown{

    private static Follower follower;

    public static int pathState = 0;
    private static ElapsedTime pathTimer;

    public static boolean color = false;

    private static Limelight3A limelight;

    public static boolean camera = false;

    public static void autonomousPathUpdate() {
        switch (pathState) {
            case 0: //moves to shoot preloads on down goal
                follower.follow(Paths.DownStartShoot());
                GlobalVars.velo = GlobalVars.low_velo;
                Intake.intake_on();
                Launcher.launcher_on();
                setPathState(1);
                break;
            case 1: //waits
                camera = false;
                if (!follower.isBusy()) {
                    camera = true;
                    if (pathTimer.seconds() > 3 || Limelight.april(color)) {
                        setPathState(100);
                    }
                }
                break;
            case 100: //shoots on down
                camera = false;
                if (pathTimer.seconds() > GlobalVars.camera_tip_time) {
                    Transfer.transfer_on();
                    setPathState(2);
                }
                break;
            case 2: //goes to get ready to intake flower
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    Intake.intake_off();
                    follower.follow(Paths.DownShootFlower());
                    setPathState(30);
                }
                break;
            case 30:
                if (pathTimer.seconds() > .5) {
                    setPathState(3);
                }
                break;
            case 3: //goes into flower
                if (!follower.isBusy()) {
                    follower.follow(Paths.DownShootFlowerControl());
                    Intake.intake_on();
                    FlowerArm.flowerServoDown();
                    setPathState(4);
                }
                break;
            case 4:
                if (!follower.isBusy() || pathTimer.seconds() > 1.0) {
                    setPathState(5);
                }
                break;
            case 5:
                if (pathTimer.seconds() > GlobalVars.flower_intake) {
                    follower.follow(Paths.DownFlowerShootControl());
                    setPathState(6);
                }
                break;
            case 6:
                if (!follower.isBusy()) {
                    follower.follow(Paths.DownFlowerShoot());
                    FlowerArm.flowerServoUp();
                    setPathState(7);
                }
                break;
            case 7:
                if (!follower.isBusy()) {
                    setPathState(8);
                }
                break;
            case 8:
                if (pathTimer.seconds() > GlobalVars.wait_at_goal) {
                    Transfer.transfer_on();
                    setPathState(9);
                }
                break;
            case 9:
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    Intake.intake_off();
                    Launcher.launcher_off();
                    follower.follow(Paths.DownPark());
                    setPathState(-1);
                }
                break;
        }
    }

    public static void setPathState(int pState) {
        pathState = pState;
        pathTimer.reset();
    }


    public static void init(HardwareMap hardwareMap) {
        FlowerArm.init(hardwareMap);
        Limelight.init(hardwareMap);
        Intake.init(hardwareMap);
        Launcher.init(hardwareMap);
        Transfer.init(hardwareMap);
        pathTimer = new ElapsedTime();
        pathTimer.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(Paths.StartDown);
        follower.update();
        setPathState(0);
    }

    public static void loop() {
        autonomousPathUpdate();
        follower.update();
    }
}



