package org.firstinspires.ftc.teamcode.commands;

import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.HiveDetectionSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LazySusanSubsystem;

public class RotateLazySusanTowardsOptimalHivePose extends CommandBase {
    private static final double OUTPUT_DIRECTION = 1.0;
    private static final double ANGLE_TOLERANCE =
            Math.toRadians(1.0);

    private static final double MAX_POWER = 0.7;
    public final PIDFController controller;
    private final FollowerSubsystem followerSubsystem;
    private final HiveDetectionSubsystem hiveDetectionSubsystem;
    private final LazySusanSubsystem lazySusanSubsystem;

    private double previousP;
    private double previousI;
    private double previousD;
    private double previousF;

    public RotateLazySusanTowardsOptimalHivePose(LazySusanSubsystem lazySusanSubsystem, FollowerSubsystem followerSubsystem, HiveDetectionSubsystem hiveDetectionSubsystem) {
        this.followerSubsystem = followerSubsystem;
        this.hiveDetectionSubsystem = hiveDetectionSubsystem;
        this.lazySusanSubsystem = lazySusanSubsystem;
        this.controller = new PIDFController(
                Preferences.LazySusanPIDF.p,
                Preferences.LazySusanPIDF.i,
                Preferences.LazySusanPIDF.d,
                Preferences.LazySusanPIDF.f
        );
        previousP = Preferences.LazySusanPIDF.p;
        previousI = Preferences.LazySusanPIDF.i;
        previousD = Preferences.LazySusanPIDF.d;
        previousF = Preferences.LazySusanPIDF.f;
        this.controller.setTolerance(0.01);
    }

    private static double wrapRadians(double angle) {
        return Math.atan2(
                Math.sin(angle),
                Math.cos(angle)
        );
    }

    @Override
    public void execute() {
        if (previousP != controller.getP()) {
            controller.setP(Preferences.LazySusanPIDF.p);
            previousP = Preferences.LazySusanPIDF.p;
        }
        if (previousI != controller.getI()) {
            controller.setI(Preferences.LazySusanPIDF.i);
            previousI = Preferences.LazySusanPIDF.i;
        }
        if (previousD != controller.getD()) {
            controller.setD(Preferences.LazySusanPIDF.d);
            previousD = Preferences.LazySusanPIDF.d;
        }
        if (previousF != controller.getF()) {
            controller.setF(Preferences.LazySusanPIDF.f);
            previousF = Preferences.LazySusanPIDF.f;
        }
        double currentAngle = lazySusanSubsystem.getCurrentAngle();
        double targetAngle = angleToHive();

        double error = wrapRadians(targetAngle - currentAngle);

        double output = controller.calculate(-error, 0.0);

        output *= OUTPUT_DIRECTION;
        output = Range.clip(output, -MAX_POWER, MAX_POWER);

        lazySusanSubsystem.setPower(output);
    }

    public double angleTo(double x, double y) {
        return Math.atan2(
                y - followerSubsystem.getPose().y(),
                x - followerSubsystem.getPose().x()
        );
    }

    public double angleToHive() {
        return angleTo(hiveDetectionSubsystem.getOptimalHivePose().x(), hiveDetectionSubsystem.getOptimalHivePose().y());
    }

}
