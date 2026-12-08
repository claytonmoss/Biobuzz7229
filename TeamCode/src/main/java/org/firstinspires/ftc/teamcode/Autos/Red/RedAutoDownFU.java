package org.firstinspires.ftc.teamcode.Autos.Red;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.AutoDownFU;

@Autonomous
public class RedAutoDownFU extends OpMode {
    @Override
    public void init() {
        AutoDownFU.init(hardwareMap);
    }

    @Override
    public void loop() {
        AutoDownFU.loop();

        telemetry.addData("path state", AutoDownFU.pathState);
        telemetry.update();
    }
}
