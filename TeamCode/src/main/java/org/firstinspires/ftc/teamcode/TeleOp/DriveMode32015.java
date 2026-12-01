package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.lib.MecanumDrive32015;

@TeleOp(group = "TeleOp", name = "DriveMode32015")
public class DriveMode32015 extends OpMode {

    MecanumDrive32015 Drive = new MecanumDrive32015();

    double forward, strafe, rotate;

    public void init() {
        Drive.init(hardwareMap);
    }

    public void loop() {
        driveloop();
        mainloop();
    }

    public void driveloop() {
        // sets controller input
        forward = gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        // call driveFieldRelative class from MecanumDrive
        Drive.driveFieldRelative(forward, strafe, rotate);

        // telemetry for funnnnnnnn!!!!!!!!!!!!!!!
        telemetry.addData("forward", forward);
        telemetry.addData("strafe", strafe);
        telemetry.addData("rotate", rotate);
    }

    public void mainloop() {

        if (gamepad2.aWasPressed()) {
            Drive.LauncherPower(1);
            Drive.IntakeBack.setPower(0.8);
        }

        if (gamepad2.yWasPressed()) {
            Drive.LauncherPower(0);
            Drive.IntakePower(0);
        }

        if (gamepad2.bWasPressed()) {
            Drive.IntakeFront.setPower(1);
        }

        if (gamepad2.xWasPressed()) {
            Drive.LauncherPower(-1);
            Drive.IntakePower(-1);
        }

        if (gamepad2.dpad_up) {
            Drive.Gate.setPosition(1);
        }

        if (gamepad2.dpad_down) {
            Drive.Gate.setPosition(0);
        }
    }
}