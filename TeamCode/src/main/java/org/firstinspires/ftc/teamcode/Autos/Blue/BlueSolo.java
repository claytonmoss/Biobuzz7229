package org.firstinspires.ftc.teamcode.Autos.Blue;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.AutoSolo;


@Autonomous
public class BlueSolo extends OpMode {
    @Override
    public void init() {
        AutoSolo.init(hardwareMap);
        AutoSolo.color = true;
    }


    @Override
    public void loop() {
        AutoSolo.loop();

        telemetry.addData("path state", AutoSolo.pathState);
        telemetry.update();
    }
}
