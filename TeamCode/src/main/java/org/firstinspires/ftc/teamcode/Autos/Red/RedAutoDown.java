package org.firstinspires.ftc.teamcode.Autos.Red;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Autos.AutoDown;

@Autonomous
public class RedAutoDown extends OpMode {
    @Override
    public void init() {
        AutoDown.init(hardwareMap);
    }

    @Override
    public void loop() {
        AutoDown.loop();
        telemetry.addData("path state", AutoDown.pathState);
        telemetry.addData("camera", AutoDown.camera);
        telemetry.update();
    }
}
