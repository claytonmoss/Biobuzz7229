package org.firstinspires.ftc.teamcode.Subsystems;

public class Distance {
    public static double goal_y = GlobalVars.goal_y;
    public static double goal_y_og = GlobalVars.goal_y;
    public static double distance = 0;

    public static double calculate_distance() {
        if (GlobalVars.position.y() > 72) {
            goal_y = 144 - goal_y_og;
        } else {
            goal_y = goal_y_og;
        }

        distance = Math.sqrt(Math.pow((GlobalVars.position.x() - 57), 2) + Math.pow((GlobalVars.position.y() - goal_y), 2));

        return distance;
    }

}
