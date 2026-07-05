package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.sun.tools.javac.util.Name;

import org.firstinspires.ftc.robotcore.external.Telemetry;

@Config
@TeleOp(name = "Teleop")
public class Teleop extends LinearOpMode {

//init
    public DcMotor leftFront;
    public DcMotor rightFront;
    public Telem telem;
    public DcMotor rightBack;
    public DcMotor leftBack;
    public DcMotor outtake;
    public DcMotor intake;
    public DcMotor transfer;

    public Telemetry telemetry;
    public static double sensitivity = 1;
    @Override
    public void runOpMode() throws InterruptedException {

        telemetry.addLine("Initialized: Press Start");

        leftFront = hardwareMap.get(DcMotor.class, "leftFrontMotor");
        leftBack = hardwareMap.get(DcMotor.class, "leftBackMotor");
        rightFront = hardwareMap.get(DcMotor.class, "rightFrontMotor");
        rightBack = hardwareMap.get(DcMotor.class, "rightBackMotor");

        outtake = hardwareMap.get(DcMotor.class, "Outtake");
        intake  = hardwareMap.get(DcMotor.class, "Inttake");
        transfer = hardwareMap.get(DcMotor.class, "Transfer");

        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        rightFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftBack.setDirection(DcMotorSimple.Direction.FORWARD);
        rightBack.setDirection(DcMotorSimple.Direction.FORWARD);
        telemetry.update();

        waitForStart();
        //isStopRequested();
        while(opModeIsActive()){
            telemetry.addLine("Running Teleop");
            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x * sensitivity;
            double rx = gamepad1.right_stick_x;

            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.0);

            leftFront.setPower((y + x + rx) / denominator);
            leftBack.setPower((y - x + rx) / denominator);
            rightFront.setPower((y - x - rx) / denominator);
            rightBack.setPower((y + x - rx) / denominator);


            //telem.Outtake();
            telemetry.update();
        }

    }
}
