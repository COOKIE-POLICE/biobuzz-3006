
package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LazySusanSubsystem;

public class RotateLazySusanTowardsPreferredAngle extends CommandBase {

    private final LazySusanSubsystem lazySusanSubsystem;

    public RotateLazySusanTowardsPreferredAngle(
            LazySusanSubsystem lazySusanSubsystem
    ) {
        this.lazySusanSubsystem = lazySusanSubsystem;

        addRequirements(lazySusanSubsystem);
    }

    @Override
    public void execute() {
        lazySusanSubsystem.setTargetAngle(Math.toRadians(Preferences.LazySusan.targetAngle));
    }
    @Override
    public void end(boolean interrupted) {
        lazySusanSubsystem.stop();
    }
}
