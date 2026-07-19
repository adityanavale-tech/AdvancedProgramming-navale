package org.firstinspires.ftc.teamcode;

import android.provider.SyncStateContract;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.localization.Pose;
import com.pedropathing.util.Constants;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.pedroPathing.constants.FConstants;
import org.firstinspires.ftc.teamcode.pedroPathing.constants.LConstants;

@Autonomous(name = "FarAuto")
public class FarAutoMeow extends LinearOpMode {
    public Follower follower;
    public int pathState;
    ElapsedTime timer = new ElapsedTime();

    @Override
    public void runOpMode() throws InterruptedException {
        follower = new Follower(hardwareMap, FConstants.class, LConstants.class);
        follower.setStartingPose(new Pose(87,14,Math.toRadians(90)));
        Paths paths = new Paths(follower);


        waitForStart();
        while(opModeIsActive()){
            follower.update();
            autoUpdate(paths);
        }




    }
    public void autoUpdate(Paths paths) {
        switch (pathState) {
            // Follow preload
            case 0:
                if (timer.milliseconds() >= 1000) {
                    follower.followPath(paths.Preload);
                    pathState = 1;
                }
                break;

            // Wait until preload path finishes
            case 1:
                if (!follower.isBusy()) {
                    follower.followPath(paths.Intake1);
                    pathState = 2;
                }
                break;

            // Wait until intake 1 finishes
            case 2:
                if (!follower.isBusy()) {
                    follower.followPath(paths.Shoot1);
                    pathState = 3;
                }
                break;

            // Wait for Shoot1 to finish, then wait 1 second
            case 3:
                if (!follower.isBusy()) {
                    timer.reset();
                    pathState = 4;
                }
                break;

            case 4:
                if (timer.milliseconds() >= 1000) {
                    follower.followPath(paths.Intake2);
                    pathState = 5;
                }
                break;

            // Wait until intake 2 finishes
            case 5:
                if (!follower.isBusy()) {
                    follower.followPath(paths.Shoot2);
                    pathState = 6;
                }
                break;

            // Wait for Shoot2 to finish, then wait 1 second
            case 6:
                if (!follower.isBusy()) {
                    timer.reset();
                    pathState = 7;
                }
                break;

            case 7:
                if (timer.milliseconds() >= 1000) {
                    pathState = 67;
                }
                break;

            default:
                break;
        }
    }
}
