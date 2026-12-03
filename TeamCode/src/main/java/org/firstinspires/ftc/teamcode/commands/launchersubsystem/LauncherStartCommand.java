
package org.firstinspires.ftc.teamcode.commands.launchersubsystem;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.util.InterpLUT;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LauncherSubsystem;

public class LauncherStartCommand extends CommandBase {

    private final LauncherSubsystem launcherSubsystem;
    private final FollowerSubsystem followerSubsystem;
    private final TargetVelocityCalculationStrategy strategy;

    private final InterpLUT interpolatedTable;

    public LauncherStartCommand(
            LauncherSubsystem launcherSubsystem,
            FollowerSubsystem followerSubsystem,
            TargetVelocityCalculationStrategy strategy
    ) {
        this.launcherSubsystem = launcherSubsystem;
        this.followerSubsystem = followerSubsystem;
        this.strategy = strategy;

        interpolatedTable = new InterpLUT();
        initializeInterpolatedTable();

        addRequirements(launcherSubsystem);
    }

    private void initializeInterpolatedTable() {
        interpolatedTable.add(0, 0);
        interpolatedTable.add(49.66, 1625);
        interpolatedTable.add(65.43, 1650);
        interpolatedTable.add(82.82, 1700);
        interpolatedTable.add(91.74, 1750);
        interpolatedTable.add(93.37, 1750);
        interpolatedTable.add(100.26, 1750);
        interpolatedTable.add(110.72, 1850);
        interpolatedTable.add(119.71, 1900);
        interpolatedTable.add(138.90, 1950);
        interpolatedTable.add(155.60, 2025);
        interpolatedTable.add(170.1182, 2230);
        interpolatedTable.add(200.0, 2400);
        interpolatedTable.add(240.0, 2600);
        interpolatedTable.add(300.0, 3000);

        interpolatedTable.createLUT();
    }

    @Override
    public void execute() {
        double targetTicks;

        switch (strategy) {
            case InterpolatedTable:
                Pose currentPose = followerSubsystem.getPose();
                Pose launchPose = followerSubsystem.getScoringLaunchPose();

                double distance = followerSubsystem.getDistance(
                        currentPose,
                        launchPose
                );

                targetTicks = interpolatedTable.get(distance);
                break;

            case Preferences:
                targetTicks = Preferences.Launcher.targetTicks;
                break;

            default:
                return;
        }

        launcherSubsystem.setTargetTicks(targetTicks);
        launcherSubsystem.start();
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
