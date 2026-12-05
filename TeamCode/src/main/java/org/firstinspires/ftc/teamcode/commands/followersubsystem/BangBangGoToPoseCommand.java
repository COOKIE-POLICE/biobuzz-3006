package org.firstinspires.ftc.teamcode.commands.followersubsystem;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;

public class BangBangGoToPoseCommand extends CommandBase {

    private static final double MAX_POWER = 0.25;

    private static final double POSITION_TOLERANCE = 1.5;
    private static final double HEADING_TOLERANCE = Math.toRadians(2);

    private static final double TIMEOUT_SECONDS = 12.0;

    private final FollowerSubsystem followerSubsystem;
    private final Pose targetPose;

    private long startTime;

    private boolean finished;
    private boolean timedOut;

    public BangBangGoToPoseCommand(
            FollowerSubsystem followerSubsystem,
            Pose targetPose
    ) {
        if (followerSubsystem == null) {
            throw new IllegalArgumentException("FollowerSubsystem cannot be null");
        }

        if (targetPose == null) {
            throw new IllegalArgumentException("Target pose cannot be null");
        }

        this.followerSubsystem = followerSubsystem;
        this.targetPose = targetPose;

        addRequirements(followerSubsystem);
    }

    @Override
    public void initialize() {
        finished = false;
        timedOut = false;
        startTime = System.nanoTime();

        followerSubsystem.stop();
    }

    @Override
    public void execute() {

        if (finished || timedOut) {
            followerSubsystem.stop();
            return;
        }

        double elapsedSeconds =
                (System.nanoTime() - startTime) / 1e9;

        if (elapsedSeconds >= TIMEOUT_SECONDS) {
            timedOut = true;
            followerSubsystem.stop();
            return;
        }

        Pose currentPose = followerSubsystem.getPose();

        double dx = targetPose.x() - currentPose.x();
        double dy = targetPose.y() - currentPose.y();

        double distance = Math.hypot(dx, dy);

        double headingError = normalizeAngle(
                targetPose.heading() - currentPose.heading()
        );

        boolean positionReached =
                distance <= POSITION_TOLERANCE;

        boolean headingReached =
                Math.abs(headingError) <= HEADING_TOLERANCE;

        if (positionReached && headingReached) {
            finished = true;
            followerSubsystem.stop();
            return;
        }

        double fieldX = 0;
        double fieldY = 0;

        if (!positionReached && distance > 0) {
            fieldX = (dx / distance) * MAX_POWER;
            fieldY = (dy / distance) * MAX_POWER;
        }

        double turn = 0;

        if (!headingReached) {
            turn = Math.signum(headingError) * MAX_POWER;
        }

        double heading = currentPose.heading();

        double robotForward =
                fieldX * Math.cos(heading)
                        + fieldY * Math.sin(heading);

        double robotLateral =
                -fieldX * Math.sin(heading)
                        + fieldY * Math.cos(heading);

        double powerMagnitude =
                Math.abs(robotForward)
                        + Math.abs(robotLateral)
                        + Math.abs(turn);

        if (powerMagnitude > MAX_POWER) {
            double scale = MAX_POWER / powerMagnitude;

            robotForward *= scale;
            robotLateral *= scale;
            turn *= scale;
        }
        followerSubsystem.follower.manual(
                robotForward,
                robotLateral,
                turn
        );
    }

    private double normalizeAngle(double angle) {
        return Math.atan2(Math.sin(angle), Math.cos(angle));
    }

    @Override
    public boolean isFinished() {
        return finished || timedOut;
    }

    @Override
    public void end(boolean interrupted) {
        followerSubsystem.stop();
    }

    public boolean timedOut() {
        return timedOut;
    }

    public Pose getTargetPose() {
        return targetPose;
    }
}