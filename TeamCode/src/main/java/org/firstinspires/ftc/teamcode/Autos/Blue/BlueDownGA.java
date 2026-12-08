package org.firstinspires.ftc.teamcode.Autos.Blue;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.AutoDownGA;

@Autonomous
public class BlueDownGA extends OpMode {
    @Override
    public void init() {
        AutoDownGA.init(hardwareMap);
        AutoDownGA.color = true;
    }


    @Override
    public void loop() {
        AutoDownGA.loop();

        telemetry.addData("path state", AutoDownGA.pathState);
        telemetry.update();
    }
}
