package org.firstinspires.ftc.teamcode.Autos.Red;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.AutoSolo;


@Autonomous
public class RedSolo extends OpMode {
    @Override
    public void init() {
        AutoSolo.init(hardwareMap);
    }


    @Override
    public void loop() {
        AutoSolo.loop();

        telemetry.addData("path state", AutoSolo.pathState);
        telemetry.update();
    }
}
