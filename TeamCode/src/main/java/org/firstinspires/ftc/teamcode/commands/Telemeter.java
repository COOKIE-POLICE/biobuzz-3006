
package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystem.BlockerSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IndicatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LauncherSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LazySusanSubsystem;

public class Telemeter extends CommandBase {

    private final Telemetry telemetry;

    private final FollowerSubsystem followerSubsystem;
    private final LauncherSubsystem launcherSubsystem;
    private final IntakeSubsystem intakeSubsystem;
    private final BlockerSubsystem blockerSubsystem;
    private final IndicatorSubsystem indicatorSubsystem;
    private final LazySusanSubsystem lazySusanSubsystem;

    public Telemeter(
            Telemetry telemetry,
            FollowerSubsystem followerSubsystem,
            LauncherSubsystem launcherSubsystem,
            IntakeSubsystem intakeSubsystem,
            BlockerSubsystem blockerSubsystem,
            IndicatorSubsystem indicatorSubsystem,
            LazySusanSubsystem lazySusanSubsystem
    ) {
        this.telemetry = telemetry;
        this.followerSubsystem = followerSubsystem;
        this.launcherSubsystem = launcherSubsystem;
        this.intakeSubsystem = intakeSubsystem;
        this.blockerSubsystem = blockerSubsystem;
        this.indicatorSubsystem = indicatorSubsystem;
        this.lazySusanSubsystem = lazySusanSubsystem;
    }

    @Override
    public void execute() {

        // Follower
        Pose pose = followerSubsystem.getPose();

        telemetry.addLine("========== FOLLOWER ==========");

        telemetry.addData("X", pose.x());
        telemetry.addData("Y", pose.y());
        telemetry.addData(
                "Heading",
                Math.toDegrees(pose.heading())
        );

        // Launcher
        telemetry.addLine("========== LAUNCHER ==========");

        telemetry.addData(
                "Target Ticks",
                launcherSubsystem.getTargetTicks()
        );

        telemetry.addData(
                "Current Ticks",
                launcherSubsystem.getCurrentTicks()
        );

        telemetry.addData(
                "Velocity Error",
                launcherSubsystem.getError()
        );

        telemetry.addData(
                "Motor Power",
                launcherSubsystem.getPower()
        );

        telemetry.addData(
                "Running",
                launcherSubsystem.isRunning()
        );

        telemetry.addData(
                "At Setpoint",
                launcherSubsystem.atSetPoint()
        );

        // Lazy Susan
        telemetry.addLine("========== LAZY SUSAN ==========");

        telemetry.addData(
                "Angle",
                Math.toDegrees(lazySusanSubsystem.getCurrentAngle())
        );

        telemetry.addData("Zero Line", 0);

        telemetry.addData(
                "Error",
                Math.toDegrees(lazySusanSubsystem.getError())
        );

        // Intake
        telemetry.addLine("========== INTAKE ==========");

        telemetry.addData(
                "Left Power",
                intakeSubsystem.getLeftPower()
        );

        telemetry.addData(
                "Right Power",
                intakeSubsystem.getRightPower()
        );

        // Blocker
        telemetry.addLine("========== BLOCKER ==========");

        telemetry.addData(
                "Position",
                blockerSubsystem.getPosition()
        );

        // Indicators
        telemetry.addLine("========== INDICATORS ==========");

        telemetry.addData(
                "Left Position",
                indicatorSubsystem.getLeftPosition()
        );

        telemetry.addData(
                "Right Position",
                indicatorSubsystem.getRightPosition()
        );

        telemetry.update();
    }
}
