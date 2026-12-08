package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Transfer {

    private static DcMotor transferMotor;

    public static void init(HardwareMap hardwareMap) {
        transferMotor = hardwareMap.get(DcMotor.class, "transfer");
        transferMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public static void transfer_on() {
        transferMotor.setPower(GlobalVars.transfer_power);
    }

    public static void transfer_off() {
        transferMotor.setPower(0);
    }

}
