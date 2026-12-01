package org.firstinspires.ftc.teamcode.AutonomousBasic;

import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.lib.MecanumDrive;

@Autonomous(group = "Auto", name = "RedShoot")
public class RedShoot extends LinearOpMode {

    MecanumDrive drive = new MecanumDrive();

    private enum State {
        Drive1,
        Wait1,
        Stop1,
        Wait2,
        Drive2,
        Wait3,
        Stop2,
    }

    private State state = State.Drive1;

    private ElapsedTime time = new ElapsedTime();

    @Override
    public void runOpMode() {

        drive.init(hardwareMap);

        waitForStart();

        drive.drive(1, 0, 0);
        sleep(550);
        drive.drive(0, 0, 0);
        sleep(1000);
        drive.drive(0,0,-1);
        sleep(320);
        drive.drive(0, 0, 0);
        drive.IntakeBack.setPower(1);
        drive.IntakeFront.setPower(1);
        drive.Launcher.setPower(1);
        sleep(5000);
        drive.IntakeBack.setPower(0);
        drive.IntakeFront.setPower(0);
        drive.Launcher.setPower(0);
    }
}
