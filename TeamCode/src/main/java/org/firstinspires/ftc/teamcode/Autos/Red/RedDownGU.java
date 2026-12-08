package org.firstinspires.ftc.teamcode.Autos.Red;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.AutoDownGU;

@Autonomous
public class RedDownGU extends OpMode {
    @Override
    public void init() {
        AutoDownGU.init(hardwareMap);
    }

    @Override
    public void loop() {
        AutoDownGU.loop();

        telemetry.addData("path state", AutoDownGU.pathState);
        telemetry.update();
    }
}
