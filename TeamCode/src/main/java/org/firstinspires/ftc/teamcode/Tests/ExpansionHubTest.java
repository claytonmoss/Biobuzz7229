package org.firstinspires.ftc.teamcode.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

//@TeleOp
public class ExpansionHubTest extends OpMode {


    @Override
    public void init() {
        DcMotor intake = hardwareMap.get(DcMotor.class, "intake");
        intake.setPower(.1);
    }

    @Override
    public void loop() {

    }
}
