package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.Subsystems.Intake;

import java.nio.channels.FileLock;

public class Paths {
    //131
    Follower follower;
    public static PoseFactory p = PoseFactory.degrees();

    public static final Pose StartPose = p.of(55, 9, 90);
    public static final Pose StartUp = p.of(32, 8.5, 270); //newer launcher
    //public static final Pose StartUp = p.of(62, 8.5, 270); //old launcher
    public static final Pose ShootUp = p.of(27, 14, 236);  //newer launcher
    //public static final Pose ShootUp = p.of(60, 12.5, 270); //old launcher
    public static final Pose ParkUp = p.of(16, 90, 270);
    public static final Pose ParkUpControl = p.of(27, 35, 270);

    public static final Pose PickupUpLine = p.of(8.5, 24, 270);
    public static final Pose PickupUpLineEnd = p.of(7.5, 13, 270);

    public static final Pose StartDown = p.of(32.4, 132.5, 90); //newer launcher
    //public static final Pose StartDown = p.of(64, 132.5, 90); //old launcher
    public static final Pose ShootDown = p.of(27, 128, 128); //newer launcher
    //public static final Pose ShootDown = p.of(60, 124, 90); //old launcher
    public static final Pose ParkDown = p.of(16, 121, 270);
    public static final Pose ParkDownControl = p.of(32, 109, 90);

    public static final Pose HiveUp = p.of(60, 33, 90);
    public static final Pose HiveDown = p.of(60, 105, 90);

    public static final Pose FlowerUp = p.of(14.5, 47.5, 180);
    public static final Pose FlowerUpControl = p.of(26, 47, 180);
    public static final Pose FlowerDownControl = p.of(48, 112, 90);
    public static final Pose FlowerDown = p.of(48, 128, 90);

    public static final Pose HiveHugDown = p.of(36, 99.3, 90);
    public static final Pose HiveHugUp = p.of(36.6, 58, 90);



    public static Path UpStartShoot() {return line(StartUp, ShootUp).linear(StartUp, ShootUp);}
    public static Path UpShootPickup() {return line(ShootUp, PickupUpLine).linear(ShootUp, PickupUpLine);}
    public static Path UpPickup() {return line(PickupUpLine, PickupUpLineEnd).linear(PickupUpLine, PickupUpLineEnd);}
    public static Path UpPickupShoot() {return line(PickupUpLineEnd, ShootUp).linear(PickupUpLineEnd, ShootUp);}
    public static Path UpPark() {return  line(ShootUp, ParkUp).linear(ShootUp, ParkUp);}
    public static Path UpParkControl() {return  line(ParkUpControl, ParkUp).linear(ParkUpControl, ParkUp);}
    public static Path UpParkControl0() {return  line(ShootUp, ParkUpControl).linear(ShootUp, ParkUpControl);}
    public static Path SoloShoot() {return  line(ParkUp, ShootDown).linear(ParkUp, ShootDown);}

    public static Path DownShootIntake() {return  line(ShootDown, PickupUpLine).linear(ShootDown, PickupUpLineEnd);}
    public static Path DownIntakeShoot() {return line(PickupUpLineEnd, ShootDown).linear(PickupUpLineEnd, ShootDown);}

    public static Path DownStartShoot() {return line(StartDown, ShootDown).linear(StartDown, ShootDown);}
    public static Path DownPark() {return line(ShootDown, ParkDown).linear(ShootDown, ParkDown);}
    public static Path DownParkUp() {return line(ShootDown, ParkDownControl).linear(ShootDown, ParkDownControl);}
    public static Path DownParkUpControl() {return line(ParkDownControl, ParkUp).linear(ParkDownControl, ParkUp);}

    public static Path GardenHiveUp() {return line(PickupUpLineEnd, HiveUp).linear(PickupUpLineEnd, HiveUp);}
    public static Path HiveUpDown() {return line(HiveUp, HiveDown).linear(HiveUp, HiveDown);}
    public static Path HiveDownUp() {return line(HiveDown, HiveUp).linear(HiveDown, HiveUp);}
    public static Path ShootDownHive() {return line(ShootDown, HiveDown).linear(ShootDown, HiveDown);}
    public static Path HiveUpGarden() {return line(HiveUp, PickupUpLineEnd).linear(HiveUp, PickupUpLineEnd);}
    public static Path HiveDownShoot() {return line(HiveDown, ShootDown).linear(HiveDown, ShootDown);}
    public static Path ShootUpHive() {return line(ShootUp, HiveUp).linear(ShootUp, HiveUp);}
    public static Path HiveUpShoot() {return line(HiveUp, ShootUp).linear(HiveUp, ShootUp);}
    public static Path DownFlowerHive() {return line(FlowerDown, HiveDown).linear(FlowerDown, HiveDown);}

    public static Path UpShootFlower() {return line(ShootUp, FlowerUpControl).linear(ShootUp, FlowerUpControl);}
    public static Path UpFlowerControl() {return line(FlowerUpControl, FlowerUp).linear(FlowerUpControl, FlowerUp);}
    public static Path UpFlowerHive() {return line(FlowerUp, HiveUp).linear(FlowerUp, HiveUp);}
    public static Path HiveUpFlower() {return line(HiveUp, FlowerUpControl).linear(HiveUp, FlowerUpControl);}
    public static Path UpFlowerShoot() {return line(FlowerUp, ShootUp).linear(FlowerUp, ShootUp);}

    public static Path DownShootFlower() {return line(ShootDown, FlowerDownControl).linear(ShootDown, FlowerDownControl);}
    public static Path DownShootFlowerControl() {return line(FlowerDownControl, FlowerDown).linear(FlowerDownControl, FlowerDown);}
    public static Path DownFlowerShootControl() {return line(FlowerDown, FlowerDownControl).linear(FlowerDown, FlowerDownControl);}
    public static Path DownFlowerShoot() {return line(FlowerDownControl, ShootDown).linear(FlowerDownControl, ShootDown);}
    public static Path FlowerUpShootDown() {return line(FlowerUp, ShootDown).linear(FlowerUp, ShootDown);}
    //public static Path FlowerUpShootDown;

    public static Path ShootDownHugHive() {return line(ShootDown, HiveHugDown).linear(ShootDown, HiveHugDown);}
    public static Path HugHiveShootDown() {return line(HiveHugDown, ShootDown).linear(HiveHugDown, ShootDown);}
    public static Path HugHiveDownUp() {return line(HiveHugDown, HiveHugUp).linear(HiveHugDown, HiveHugUp);}
    public static Path HugHiveUpDown() {return line(HiveHugUp, HiveHugDown).linear(HiveHugUp, HiveHugDown);}
    public static Path UpHiveHugFlower() {return line(HiveHugUp, FlowerUpControl).linear(HiveHugUp, FlowerUpControl);}
    public static Path DownHiveHugUpFlower() {return line(HiveHugDown, FlowerUpControl).linear(HiveHugDown, FlowerUpControl);}
    public static Path FlowerUpHiveHug() {return line(FlowerUp, HiveHugUp).linear(FlowerUp, HiveHugUp);}

}
