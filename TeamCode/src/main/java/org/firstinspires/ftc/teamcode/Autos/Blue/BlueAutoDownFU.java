package org.firstinspires.ftc.teamcode.Autos.Blue;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.AutoDownFU;

@Autonomous
public class BlueAutoDownFU extends OpMode {
    @Override
    public void init() {
        AutoDownFU.init(hardwareMap);
        AutoDownFU.color = true;
    }

    @Override
    public void loop() {
        AutoDownFU.loop();

        telemetry.addData("path state", AutoDownFU.pathState);
        telemetry.update();
    }
}
