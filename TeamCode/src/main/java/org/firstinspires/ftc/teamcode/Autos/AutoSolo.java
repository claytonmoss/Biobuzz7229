package org.firstinspires.ftc.teamcode.Autos;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.Subsystems.GlobalVars;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Launcher;
import org.firstinspires.ftc.teamcode.Subsystems.Limelight;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class AutoSolo{

    private static Follower follower;

    public static int pathState = 0;
    private static ElapsedTime pathTimer;

    public static final PoseFactory p = PoseFactory.degrees();
    public final Pose start = Paths.StartUp;
    public static boolean color = false;
    private static Limelight3A limelight;


    public static void autonomousPathUpdate() {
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
                    Intake.intake_on();
                    follower.follow(Paths.UpPickup());
                    setPathState(4);
                }
                break;
            case 4: //tells when arrives at garden
                if (!follower.isBusy()) {
                    setPathState(52);
                }
                break;
            case 52: //waits three seconds at the garden, then moves to before
                if (pathTimer.seconds() > GlobalVars.garden_intake) {
                    follower.follow(Paths.GardenHiveUp());
                    Intake.intake_off();
                    setPathState(51);
                }
            case 51: //drives under the hive
                if (!follower.isBusy()) {
                    follower.follow(Paths.HiveUpDown());
                    setPathState(50);
                }
            case 50: //goes to shoot on down hive
                if (!follower.isBusy()) {
                    follower.follow(Paths.SoloShoot());
                    setPathState(53);
                }
                break;
            case 53:
                if (!follower.isBusy()) {
                    setPathState(54);
                }
                break;
            case 54://detects
                if (pathTimer.seconds() > GlobalVars.camera_time) {
                    setPathState(7);
                }
                if (Limelight.april(color)) {
                    setPathState(5);
                }
                break;



            case 5: //shoots on down cell
                if (!follower.isBusy() && pathTimer.seconds() > GlobalVars.wait_at_goal) {
                    GlobalVars.velo = GlobalVars.low_velo;
                    Intake.intake_on();
                    Transfer.transfer_on();
                    setPathState(6);
                }
                break;

            case 7: //parks
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Launcher.launcher_off();
                    Transfer.transfer_off();
                    Intake.intake_off();
                    follower.follow(Paths.DownPark());
                    setPathState(-1);
                }
                break;


            case 18: //moves to hive
                if (!follower.isBusy()) {
                    follower.follow(Paths.ShootDownHive());
                    setPathState(19);
                }
                break;
            case 19: //moves through hive
                if (!follower.isBusy()) {
                    follower.follow(Paths.HiveDownUp());
                    setPathState(20);
                }
                break;
            case 20: //moves to shoot on Up
                if (!follower.isBusy()) {
                    follower.follow(Paths.HiveUpShoot());
                    setPathState(21);
                }
                break;
            case 21: //waits
                if (!follower.isBusy()) {
                    setPathState(22);
                }
                break;
            case 22: //shoots on Up
                if (pathTimer.seconds() > GlobalVars.wait_at_goal) {
                    Intake.intake_on();
                    Transfer.transfer_on();
                    setPathState(23);
                }
                break;
            case 23: //park
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    follower.follow(Paths.UpPark());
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

    public static void loop() {
        follower.update();
        autonomousPathUpdate();
    }
}
