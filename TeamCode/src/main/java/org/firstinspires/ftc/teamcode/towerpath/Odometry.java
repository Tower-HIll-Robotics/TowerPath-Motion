package org.firstinspires.ftc.teamcode.towerpath;

import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

/*
 * TowerPath Motion Library
 * Developed by FTC Team 22730 Tower Patch Kids
 *
 * Odometry.java - Class for interfacing with GoBilda Odometry system
 * Works with GoBilda Pinpoint Odometry Computer with 2 tracking wheels
 */

public class Odometry {
    private final GoBildaPinpointDriver pinpoint;

    private volatile double x = 0;
    private volatile double y = 0;
    private volatile double theta = 0;

    public Odometry(HardwareMap hwMap) {
        pinpoint = hwMap.get(GoBildaPinpointDriver.class, "pinpoint");
    }

    public void calibrate() {
        pinpoint.resetPosAndIMU();
    }

    public float[] getPose() {
        float x = (float)this.x;
        float y = (float)this.y;
        float theta = (float)this.theta;
        return new float[] {x, y, theta};
    }

    public void setPose(double x, double y, double theta) {
        pinpoint.setPosition(new Pose2D((x, y, Math.toRadians(theta)));
        this.x = x;
        this.y = y;
        this.theta = theta;
    }
}
