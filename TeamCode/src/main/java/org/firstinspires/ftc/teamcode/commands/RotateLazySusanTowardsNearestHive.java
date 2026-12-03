
package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LazySusanSubsystem;

public class RotateLazySusanTowardsNearestHive extends CommandBase {

    private final FollowerSubsystem followerSubsystem;
    private final LazySusanSubsystem lazySusanSubsystem;

    public RotateLazySusanTowardsNearestHive(
            LazySusanSubsystem lazySusanSubsystem,
            FollowerSubsystem followerSubsystem
    ) {
        this.lazySusanSubsystem = lazySusanSubsystem;
        this.followerSubsystem = followerSubsystem;

        addRequirements(lazySusanSubsystem);
    }

    @Override
    public void execute() {
        Pose nearestHivePose = followerSubsystem.getNearestHivePose();

        double targetAngle = followerSubsystem.angleTo(nearestHivePose);

        lazySusanSubsystem.setTargetAngle(targetAngle);
    }

    @Override
    public void end(boolean interrupted) {
        lazySusanSubsystem.stop();
    }
}
