package org.firstinspires.ftc.teamcode.Autos;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Subsystems.GlobalVars;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Launcher;
import org.firstinspires.ftc.teamcode.Subsystems.Limelight;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class AutoUpPreload extends OpMode {

    private Follower follower;

    private int pathState = 0;
    private ElapsedTime pathTimer;

    public static final PoseFactory p = PoseFactory.degrees();
    public final Pose start = Paths.StartUp;


    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0: //moves to shoot preloads on up goal
                follower.follow(Paths.UpStartShoot());
                Intake.intake_on();
                Launcher.launcher_on();
                setPathState(1);
                break;
            case 1: //shoots preloads on up goal
                if (!follower.isBusy()) {
                    if (pathTimer.seconds() > GlobalVars.launcher_time) {
                        Transfer.transfer_on();
                        setPathState(2);
                    }
                }
                break;
            case 2: //parks
                if (pathTimer.seconds() > GlobalVars.shoot_time) {
                    Transfer.transfer_off();
                    Intake.intake_off();
                    Launcher.launcher_off();
                    follower.follow(Paths.UpPark());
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
        telemetry.update();
    }
}
