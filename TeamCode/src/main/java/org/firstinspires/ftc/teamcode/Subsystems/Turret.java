package org.firstinspires.ftc.teamcode.Subsystems;

import static java.lang.Math.abs;
import static java.lang.Math.atan;
import static java.lang.Math.atan2;
import static java.lang.Math.copySign;

public class Turret {

    public static double power = 0;
    public static double goal_y = GlobalVars.goal_y;
    public static double goal_y_low = GlobalVars.goal_y;



    public static double get_power() {
        if (GlobalVars.position.y() > 72) {
            goal_y = 144 - goal_y_low;
        } else {
            goal_y = goal_y_low;
        }

        double angleToGoal = Math.atan2(goal_y - GlobalVars.position.y(), GlobalVars.goal_x - GlobalVars.position.x());

        ///How far to turn from the current heading, wrapped to [-180, 180]
        double turnRad = normalizeAngle(angleToGoal - (GlobalVars.position.heading() - (1 * Math.PI)));
        double turnDeg = Math.toDegrees(turnRad);


        if (abs(turnDeg)/50 < 1) {
            return turnDeg/50;
        } else {
            return turnDeg/30;
        }
        //return Math.pow(turnDeg/15, 1.5);
    }

    /** Wraps an angle in radians into the range [-PI, PI]. */
    private static double normalizeAngle(double angle) {
        while (angle > Math.PI) angle -= 2 * Math.PI;
        while (angle < -Math.PI) angle += 2 * Math.PI;
        return angle;
    }

}
