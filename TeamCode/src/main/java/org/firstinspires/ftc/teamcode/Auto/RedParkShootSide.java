package org.firstinspires.ftc.teamcode.Auto;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.lib.MecanumDrive;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(group = "Auto", name = "RedParkShootSide")
public class RedParkShootSide extends OpMode {

    private Follower follower;
    MecanumDrive drive = new MecanumDrive();
    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(60, 7, 90);
    private final Pose GoToPose = p.of(60, 35, 90);
    private final Pose middlePose = p.of(97, 35, 90);
    private final Pose endPose = p.of(127, 141, 90);

    public void init() {


        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);

        Scheduler.schedule(sequential(
                follow(follower, GoTo()),
                follow(follower, middle()),
                follow(follower, end())
        ));
    }

    public void loop() {

        follower.update();
        Scheduler.execute();

    }

    public Path GoTo() {
        return line(startPose, GoToPose).linear(startPose, GoToPose);
    }

    public Path middle() {
        return line(GoToPose, middlePose).linear(GoToPose, middlePose);
    }

    public Path end() {
        return line(middlePose, endPose).linear(middlePose, endPose);
    }

}
