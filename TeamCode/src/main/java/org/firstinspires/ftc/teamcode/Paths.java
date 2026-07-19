package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Pose;
import com.pedropathing.pathgen.BezierCurve;
import com.pedropathing.pathgen.BezierLine;
import com.pedropathing.pathgen.PathChain;

public class Paths {
    public PathChain Preload;
    public PathChain Intake1;
    public PathChain Shoot1;
    public PathChain Intake2;
    public PathChain Shoot2;

    public Paths(Follower follower) {
        Preload = follower.pathBuilder().addPath(
                        new BezierLine(
                                new Pose(87.000, 9.000),

                                new Pose(86.000, 23.000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(70))

                .build();

        Intake1 = follower.pathBuilder().addPath(
                        new BezierCurve(
                                new Pose(86.000, 23.000),
                                new Pose(93.2, 38.3),
                                new Pose(127.000, 35.000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(70), Math.toRadians(-6))

                .build();

        Shoot1 = follower.pathBuilder().addPath(
                        new BezierLine(
                                new Pose(127.000, 35.000),

                                new Pose(86.000, 14.000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(-6), Math.toRadians(70))

                .build();

        Intake2 = follower.pathBuilder().addPath(
                        new BezierLine(
                                new Pose(86.000, 14.000),

                                new Pose(129.000, 11.000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(70), Math.toRadians(-6))

                .build();

        Shoot2 = follower.pathBuilder().addPath(
                        new BezierLine(
                                new Pose(135.000, 11.000),

                                new Pose(87.1, 14.1)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(-6), Math.toRadians(70))

                .build();
    }
}