package org.firstinspires.ftc.teamcode.Subsystems;

import com.pedropathing.math.Pose;

public class GlobalVars {

    public static double low_velo = 1490;
    public static double high_velo = low_velo;

    public static double velo = low_velo;

    public static double transfer_power = 1;
    public static double intake_speed = .9;

    public static double F = 15;
    //15
    public static double P = 170;
    //170

    public static boolean color = false;

    public static Pose position;
    public static double goal_x = 59;
    public static double goal_y = 57;
    public static double distance_to_goal;
    public static double lin_velo;

    public static double m = 3.65;
    //8.2 (use 8.1) //4
    public static double b = 1311;
    //1092 //1311

    public static double shoot_time = 0.9;
    public static double camera_time = 2.0;
    public static double camera_tip_time = 4.0;
    public static double wait_at_goal = .4;
    public static double launcher_time = 3.0;
    public static double flower_intake = 0.8;
    public static double flower_path_time = 0.7;
    public static double garden_intake = 0.45;

}
