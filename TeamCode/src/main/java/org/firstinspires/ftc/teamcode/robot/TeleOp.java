package org.firstinspires.ftc.teamcode.robot;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp
public class TeleOp extends Robot {
    @Override
    public void runOpMode() throws InterruptedException {
        init(Subsystem.alliance, false);

        waitForStart();

        teleOp();
    }
}