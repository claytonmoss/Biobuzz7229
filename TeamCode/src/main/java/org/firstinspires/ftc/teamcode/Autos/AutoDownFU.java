package org.firstinspires.ftc.teamcode.Autos;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Subsystems.FlowerArm;
import org.firstinspires.ftc.teamcode.Subsystems.GlobalVars;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Launcher;
import org.firstinspires.ftc.teamcode.Subsystems.Limelight;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class AutoDownFU {

    private static Follower follower;

    public static int pathState = 0;
    private static ElapsedTime pathTimer;

    public static boolean color = false;

    private static Limelight3A limelight;

    public static void autonomousPathUpdate() {
        switch (pathState) {
            case 0: //moves to shoot preloads on down goal
                follower.follow(Paths.DownStartShoot());
                Intake.intake_on();
                Launcher.launcher_on();
                setPathState(1);
                break;
            case 1: //shoots preloads
                if (!follower.isBusy()) {
                    setPathState(200);

                }
                break;
            case 200:
                if (pathTimer.seconds() > 15 || Limelight.april(color)) {
                    if (pathTimer.seconds() > GlobalVars.launcher_time) {
                        Transfer.transfer_on();
                        setPathState(2);
                    }
                }
                break;
            case 2: //goes to get ready to intake flower
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    Intake.intake_off();
                    FlowerArm.flowerServoDown();
                    follower.follow(Paths.DownShootFlower());
                    setPathState(3);
                }
                break;
            case 3: //goes into flower
                if (!follower.isBusy()) {
                    follower.follow(Paths.DownShootFlowerControl());
                    Intake.intake_on();

                    setPathState(4);
                }
                break;
            case 4: //waits
                if (!follower.isBusy() || pathTimer.seconds() > GlobalVars.flower_path_time) {
                    setPathState(5);
                }
                break;
            case 5: //intakes from flower
                if (pathTimer.seconds() > GlobalVars.flower_intake) {
                    follower.follow(Paths.DownFlowerShootControl());
                    setPathState(6);
                }
                break;
            case 6: //goes to shoot flower
                if (!follower.isBusy()) {
                    follower.follow(Paths.DownFlowerShoot());
                    FlowerArm.flowerServoUp();
                    setPathState(7);
                }
                break;
            case 7: //waits
                if (!follower.isBusy()) {
                    setPathState(8);
                }
                break;
            case 8: //moves to shoot pos
                if (pathTimer.seconds() > GlobalVars.wait_at_goal) {
                    Transfer.transfer_on();
                    setPathState(9);
                }
                break;
            case 9:
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    Intake.intake_off();
                    follower.follow(Paths.ShootDownHive());
                    setPathState(10);
                }
                break;
            case 10:
                if (!follower.isBusy()) {
                    follower.follow(Paths.HiveDownUp());
                    setPathState(11);
                }
                break;
            case 11:
                if (!follower.isBusy()) {
                    Intake.intake_on();
                    follower.follow(Paths.HiveUpFlower());
                    setPathState(12);
                }
                break;
            case 12:
                if (!follower.isBusy()) {
                    FlowerArm.flowerServoDown();
                    Intake.intake_on();
                    follower.follow(Paths.UpFlowerControl());
                    setPathState(130);
                }
                break;
            case 130:
                if (!follower.isBusy() || pathTimer.seconds() > GlobalVars.flower_path_time) {
                    setPathState(13);
                }
                break;
            case 13:
                if (pathTimer.seconds() > GlobalVars.flower_intake) {
                    follower.follow(Paths.UpFlowerShoot());
                    setPathState(140);
                }
                break;
            case 140:
                if (!follower.isBusy()) {
                    follower.follow(Paths.ShootUpHive());
                    setPathState(14);
                }
                break;
            case 14:
                if (!follower.isBusy()) {
                    follower.follow(Paths.HiveUpDown());
                    Intake.intake_off();
                    setPathState(15);
                }
                break;
            case 15:
                if (!follower.isBusy()) {
                    follower.follow(Paths.HiveDownShoot());
                    setPathState(16);
                }
                break;
            case 16:
                if (!follower.isBusy()) {
                    setPathState(17);
                }
                break;
            case 17:
                if (pathTimer.seconds() > GlobalVars.wait_at_goal) {
                    Transfer.transfer_on();
                    Intake.intake_on();
                    setPathState(18);
                }
                break;
            case 18:
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    Intake.intake_off();
                    Launcher.launcher_off();
                    follower.follow(Paths.DownPark());
                    setPathState(-1);
                }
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
