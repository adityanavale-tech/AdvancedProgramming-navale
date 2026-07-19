package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.List;

@TeleOp(name = "Loop Time")
public class LoopTime extends LinearOpMode {

    public List<LynxModule> hubs;
    @Override
    public void runOpMode(){
        hubs = hardwareMap.getAll(LynxModule.class);
        waitForStart();
        ElapsedTime actionTimer = new ElapsedTime();
        double sumOpMode = 0;
        actionTimer.reset();
        int counter = 0;
        double avg = 0;
        while (opModeIsActive()){
            double time = actionTimer.milliseconds();
            actionTimer.reset();
            sumOpMode += time;
            counter++;
            if(counter == 50){
                avg = sumOpMode/50;
            }
            for(LynxModule hub:hubs){
                hub.clearBulkCache();
            }

            telemetry.addData("Loop Time", "%.2f ms", time);
            telemetry.addData("Frequency", "%.1f ms", 1000/time);

        }
        telemetry.addData("Average LoopTime in Opmode: ", "%.2f ms", sumOpMode/counter);
        telemetry.addData("Average LoopTime in 50 loops: ", "%.2f ms", avg);
    }
}
