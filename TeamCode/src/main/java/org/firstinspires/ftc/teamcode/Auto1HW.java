package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Pose;
import com.pedropathing.pathgen.BezierCurve;
import com.pedropathing.pathgen.BezierLine;
import com.pedropathing.pathgen.Path;
import com.pedropathing.pathgen.PathChain;
import com.pedropathing.util.Constants;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.constants.FConstants;
import org.firstinspires.ftc.teamcode.pedroPathing.constants.LConstants;

@Autonomous(name = "Auto1")
public class Auto1HW extends LinearOpMode {
    private Follower follower;
    public PathChain pathChain;
    public int pathState;
    public Paths paths;






    public static class Paths {
        public PathChain shootpreload;
        public PathChain intakeSpike2;
        public PathChain shootSpike2;
        public PathChain intakeSpike1;
        public PathChain shootSpike1;
        public PathChain intakeSpike3;
        public PathChain shootSpike3;

        public Paths(Follower follower) {
            shootpreload = follower.pathBuilder()
                    .addPath(
                            new BezierLine(
                                    new Pose(121.651, 121.667),
                                    new Pose(90.206, 84.229)
                            )
                    )
                    .setLinearHeadingInterpolation(Math.toRadians(37), Math.toRadians(0))
                    .setZeroPowerAccelerationMultiplier(3)
                    .build();

            intakeSpike2 = follower.pathBuilder()
                    .addPath(
                            new BezierCurve(
                                    new Pose(90.206, 84.229),
                                    new Pose(104.484, 55.163),
                                    new Pose(122.022, 57.796)
                            )
                    )
                    .setTangentHeadingInterpolation()
                    .build();

            shootSpike2 = follower.pathBuilder()
                    .addPath(
                            new BezierLine(
                                    new Pose(122.022, 57.796),
                                    new Pose(90.356, 84.337)
                            )
                    )
                    .setTangentHeadingInterpolation()
                    .setReversed(true)
                    .setZeroPowerAccelerationMultiplier(3)
                    .build();

            intakeSpike1 = follower.pathBuilder()
                    .addPath(
                            new BezierLine(
                                    new Pose(90.356, 84.337),
                                    new Pose(123.884, 82.532)
                            )
                    )
                    .setTangentHeadingInterpolation()
                    .build();

            shootSpike1 = follower.pathBuilder()
                    .addPath(
                            new BezierLine(
                                    new Pose(123.884, 82.532),
                                    new Pose(90.399, 84.709)
                            )
                    )
                    .setTangentHeadingInterpolation()
                    .setReversed(true)
                    .setZeroPowerAccelerationMultiplier(3)
                    .build();

            intakeSpike3 = follower.pathBuilder()
                    .addPath(
                            new BezierCurve(
                                    new Pose(90.399, 84.709),
                                    new Pose(92.684, 28.155),
                                    new Pose(122.888, 34.614)
                            )
                    )
                    .setTangentHeadingInterpolation()
                    .build();

            shootSpike3 = follower.pathBuilder()
                    .addPath(
                            new BezierLine(
                                    new Pose(122.888, 34.614),
                                    new Pose(92.959, 121.806)
                            )
                    )
                    .setTangentHeadingInterpolation()
                    .setReversed(true)
                    .setZeroPowerAccelerationMultiplier(3)
                    .build();
        }
    }





    @Override
    public void runOpMode() throws InterruptedException {
        //init
        Constants.setConstants(FConstants.class,LConstants.class);
        follower = new Follower(hardwareMap,FConstants.class,LConstants.class);
        follower.setStartingPose(new Pose(121.651, 121.667,Math.toRadians(37)));
        telemetry.addLine("Initialized");
        telemetry.addLine("Wait for start");
        paths = new Paths(follower);


        waitForStart();
        while(opModeIsActive()){
            //loop
            autonoumusPathupdatez();
            telemetry.update();
            follower.update();


        }
    }



    public void autonoumusPathupdatez(){
        switch (pathState){
            case 0:
                if(!follower.isBusy()){
                    follower.followPath(paths.shootpreload, true);
                    pathState++;
                }
                break;
            case 1:
                if(!follower.isBusy()){
                    follower.followPath(paths.intakeSpike2, true);
                    pathState++;
                }
                break;
            case 2:
                if(!follower.isBusy()){
                    follower.followPath(paths.shootSpike2, true);
                    pathState++;

                }
                break;
            case 3:
                if(!follower.isBusy()){
                    follower.followPath(paths.intakeSpike1, true);
                    pathState++;
                }
                break;
            case 4:
                if(!follower.isBusy()){
                    follower.followPath(paths.shootSpike1, true);
                    pathState++;
                }
                break;
            case 5:
                if(!follower.isBusy()){
                    follower.followPath(paths.intakeSpike3, true);
                    pathState++;
                }
                break;
            case 6:
                if(!follower.isBusy()){
                    follower.followPath(paths.shootSpike3, true);
                    pathState++;
                }
                break;
            case 7:
                pathState = 67;
                break;

//            default:
//                pathState = 0;
        }

    }










}
