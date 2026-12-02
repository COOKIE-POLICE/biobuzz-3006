package org.firstinspires.ftc.teamcode.commands.launchersubsystem;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.subsystem.LauncherSubsystem;

public class LauncherStartCommand extends CommandBase {
    private final LauncherSubsystem launcherSubsystem;
    private final TargetVelocityCalculationStrategy targetVelocityCalculationStrategy;

    public LauncherStartCommand(LauncherSubsystem launcherSubsystem, TargetVelocityCalculationStrategy targetVelocityCalculationStrategy) {
        this.launcherSubsystem = launcherSubsystem;
        this.targetVelocityCalculationStrategy = targetVelocityCalculationStrategy;
        addRequirements(launcherSubsystem);
    }

    @Override
    public void execute() {
        if (targetVelocityCalculationStrategy == TargetVelocityCalculationStrategy.Preferences) {
            launcherSubsystem.update(Preferences.Launcher.targetTicks);
        }
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}