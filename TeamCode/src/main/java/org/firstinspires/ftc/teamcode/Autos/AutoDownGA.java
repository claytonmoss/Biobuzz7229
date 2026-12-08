package org.firstinspires.ftc.teamcode.Autos;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Subsystems.GlobalVars;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Launcher;
import org.firstinspires.ftc.teamcode.Subsystems.Limelight;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class AutoDownGA {

    private static Follower follower;

    public static int pathState = 0;
    private static ElapsedTime pathTimer;
    public static boolean color = false;

    private static Limelight3A limelight;



    public static void autonomousPathUpdate() {
        switch (pathState) {
            case 0: //moves to shoot preloads on down
                follower.follow(Paths.DownStartShoot());
                GlobalVars.velo = GlobalVars.low_velo;
                Intake.intake_on();
                Launcher.launcher_on();
                setPathState(1);
                break;
            case 1: //shoots preloads on down
                if (!follower.isBusy()) {
                    if (pathTimer.seconds() > 13 || Limelight.april(color)) {
                        Transfer.transfer_on();
                        setPathState(20);
                    }
                }
                break;
            case 2: //moves to prepare to intake garden
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    follower.follow(Paths.DownShootIntake());
                    setPathState(4);
                }
                break;
            case 4: //moves into garden
                if (!follower.isBusy()) {
                    follower.follow(Paths.UpPickup());
                    Intake.intake_on();
                    setPathState(5);
                }
                break;
            case 5: //moves to shoot on down goal
                if (pathTimer.seconds() > GlobalVars.garden_intake){
                    follower.follow(Paths.DownIntakeShoot());
                    setPathState(8);
                }
                break;
            case 8: //parks
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Launcher.launcher_off();
                    Intake.intake_off();
                    Transfer.transfer_off();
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
