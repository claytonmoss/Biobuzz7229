package org.firstinspires.ftc.teamcode.Autos.Blue;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.AutoSolo;
import org.firstinspires.ftc.teamcode.Autos.AutoTulip;


@Autonomous
public class BlueTulip extends OpMode {
    @Override
    public void init() {
        AutoTulip.init(hardwareMap);
        AutoTulip.color = true;
    }


    @Override
    public void loop() {
        AutoTulip.loop();

        telemetry.addData("path state", AutoTulip.pathState);
        telemetry.update();
    }
}
