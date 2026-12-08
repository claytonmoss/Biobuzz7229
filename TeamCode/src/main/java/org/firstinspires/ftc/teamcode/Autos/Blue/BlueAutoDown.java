package org.firstinspires.ftc.teamcode.Autos.Blue;


import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.AutoDown;

@Autonomous
public class BlueAutoDown extends OpMode {
    @Override
    public void init() {
        AutoDown.init(hardwareMap);
        AutoDown.color = true;
    }

    @Override
    public void loop() {
        telemetry.addData("path state", AutoDown.pathState);
        telemetry.addData("camera", AutoDown.camera);
        telemetry.update();
        AutoDown.loop();
    }
}
