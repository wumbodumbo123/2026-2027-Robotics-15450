package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, driveConfig),
                new Foresight(foresightConfig)
        );
    }

    public static MecanumConfig driveConfig = new MecanumConfig(
        c -> {
            c.frontLeftName.set("leftFront");
            c.frontRightName.set("rightFront");
            c.backLeftName.set("leftBack");
            c.backRightName.set("rightBack");

            c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
            c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
            c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
            c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
        }
    );

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        c.xPodOffset.set(5.210253497746986);
        c.yPodOffset.set(-6.392503272830032);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.16339326886360325);
                Controller secondaryTranslationalForward = Controller.proportional(0.06036944689654855);
                Controller primaryTranslationalLateral = Controller.proportional(0.19658202430963487);
                Controller secondaryTranslationalLateral = Controller.proportional(0.07263180521397891);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.008959550859209445));
                c.brake.set(Controller.proportionalFeedforward(0.007615618230328028));

                c.headingFeedback.set(Controller.proportional(4.715628246779844));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.05135959922495469, 0.0050092178461863725));

                c.linearBrakeCoefficients.set(Matrix.diag(0.09733523783076456, 0.03661609402105986));
                c.quadraticBrakeCoefficients.set(Matrix.diag(6.146908326792286E-4, 0.0014428060626309827));

                c.maxAchievableForwardVelocity.set(107.89288835662364);
                c.maxAchievableStrafeVelocity.set(83.76157880221304);
                c.naturalForwardDeceleration.set(41.39855551254236);
                c.naturalStrafeDeceleration.set(94.33058886699708);
            }
    );
}