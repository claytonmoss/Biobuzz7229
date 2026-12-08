package org.firstinspires.ftc.teamcode.Subsystems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

public class Limelight {

    private static Limelight3A limelight;

    public boolean red = false;

    public static void init(HardwareMap hardwareMap) {
        limelight = hardwareMap.get(Limelight3A.class, "limelight");

        //telemetry.setMsTransmissionInterval(11);

        limelight.pipelineSwitch(0);

        limelight.start();
    }

    public void loop() {
        LLResult result = limelight.getLatestResult();
        if (result != null) {
            if (result.isValid()) {
                Pose3D botpose = result.getBotpose();
                telemetry.addData("tx", result.getTx());
                telemetry.addData("ty", result.getTy());
                telemetry.addData("Botpose", botpose.toString());
                telemetry.addData("#", result.getFiducialResults().size());

                //List<LLResultTypes.FiducialResult> tag = result.getFiducialResults();

                for (LLResultTypes.FiducialResult tag: result.getFiducialResults()){
                    telemetry.addData("id", tag.getFiducialId());
                }

            }
        }
    }

    public static boolean april(boolean color) {
        LLResult result = limelight.getLatestResult();
        if (result != null) {
            if (result.isValid()) {
                for (LLResultTypes.FiducialResult tag : result.getFiducialResults()) {
                    if (color && tag.getFiducialId() >= 38 && tag.getFiducialId() <= 45) {
                        return true;
                    } else if (!color && tag.getFiducialId() >= 30 && tag.getFiducialId() <= 37) {
                        return true;
                    }
                }

            }
        }
        return false;
    }


}
