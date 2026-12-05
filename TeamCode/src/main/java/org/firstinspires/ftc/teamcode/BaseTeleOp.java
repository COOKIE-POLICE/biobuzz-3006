package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.dfrobot.HuskyLens;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.commands.RotateLazySusanTowardsNearestHive;
import org.firstinspires.ftc.teamcode.commands.RotateLazySusanTowardsPreferredAngle;
import org.firstinspires.ftc.teamcode.commands.blockersubsystem.AdmitCommand;
import org.firstinspires.ftc.teamcode.commands.blockersubsystem.PreventCommand;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.GoToPoseCommand;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.RobotCentricCommand;
import org.firstinspires.ftc.teamcode.commands.intakesubsystem.IntakeEjectCommand;
import org.firstinspires.ftc.teamcode.commands.intakesubsystem.IntakeStartCommand;
import org.firstinspires.ftc.teamcode.commands.intakesubsystem.IntakeStopCommand;
import org.firstinspires.ftc.teamcode.commands.launchersubsystem.LauncherStartCommand;
import org.firstinspires.ftc.teamcode.commands.launchersubsystem.LauncherStopCommand;
import org.firstinspires.ftc.teamcode.commands.launchersubsystem.TargetVelocityCalculationStrategy;
import org.firstinspires.ftc.teamcode.subsystem.BlockerSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IndicatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LauncherSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LazySusanSubsystem;


@TeleOp(name = "Base TeleOp")
public class BaseTeleOp extends CommandOpMode {
    protected Pose audience;
    protected Pose scoring;
    GamepadEx gamepad;
    private FollowerSubsystem followerSubsystem;
    private LauncherSubsystem launcherSubsystem;
    private IntakeSubsystem intakeSubsystem;
    private BlockerSubsystem blockerSubsystem;
    private IndicatorSubsystem indicatorSubsystem;
    private LazySusanSubsystem lazySusanSubsystem;


    public BaseTeleOp() {
    }

    @Override
    public void preRun() {
        gamepad.getGamepadButton(Preferences.goToLaunchAudiencePoseButton)
                .whenPressed(new GoToPoseCommand(followerSubsystem, followerSubsystem.getAudienceLaunchPose()));

        gamepad.getGamepadButton(Preferences.goToLaunchScoringPoseButton)
                .whenPressed(new GoToPoseCommand(followerSubsystem, followerSubsystem.getScoringLaunchPose()));

        gamepad.getGamepadButton(Preferences.launchButton)
                .toggleWhenPressed(
                        new LauncherStartCommand(launcherSubsystem, followerSubsystem, TargetVelocityCalculationStrategy.Preferences),
                        new LauncherStopCommand(launcherSubsystem)
                );

        new Trigger(() -> gamepad.getTrigger(Preferences.intakeTrigger) > 0)
                .whileActiveOnce(
                        new IntakeStartCommand(intakeSubsystem)
                )
                .whenInactive(
                        new IntakeStopCommand(intakeSubsystem)
                );

        new Trigger(() -> gamepad.getTrigger(Preferences.ejectTrigger) > 0)
                .whileActiveOnce(
                        new IntakeEjectCommand(intakeSubsystem)
                )
                .whenInactive(
                        new IntakeStopCommand(intakeSubsystem)
                );

        gamepad.getGamepadButton(Preferences.blockButton)
                .whenPressed(new AdmitCommand(blockerSubsystem))
                .whenReleased(new PreventCommand(blockerSubsystem));

        Trigger atLauncherSetPoint = new Trigger(() -> launcherSubsystem.atSetPoint());

        atLauncherSetPoint
                .whileActiveOnce(new InstantCommand(() -> indicatorSubsystem.turnGreen(), indicatorSubsystem));

        atLauncherSetPoint
                .negate()
                .whileActiveOnce(new InstantCommand(() -> indicatorSubsystem.turnRed(), indicatorSubsystem));
        followerSubsystem.setDefaultCommand(
                new RobotCentricCommand(followerSubsystem)
        );
        lazySusanSubsystem.setDefaultCommand(new RotateLazySusanTowardsPreferredAngle(lazySusanSubsystem));
    }

    @Override
    public void initialize() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        gamepad = new GamepadEx(gamepad1);
        followerSubsystem = new FollowerSubsystem(hardwareMap, gamepad, Preferences.StartingPoses.blueAudience);
        launcherSubsystem = new LauncherSubsystem(hardwareMap);
        intakeSubsystem = new IntakeSubsystem(hardwareMap);
        indicatorSubsystem = new IndicatorSubsystem(hardwareMap);
        lazySusanSubsystem = new LazySusanSubsystem(hardwareMap);
        blockerSubsystem = new BlockerSubsystem(hardwareMap);
    }

    @Override
    public void run() {
        super.run();
        scheduleRobotCentricIfAnyJoystickIsMoved();
        followerSubsystem.update();
        telemetry.addData("Launcher Error", launcherSubsystem.getError());
        telemetry.addData("Lazy Susan Error", lazySusanSubsystem.getError());
        telemetry.addData("Zero Line", 0);

        telemetry.addData("X", followerSubsystem.getPose().x());
        telemetry.addData("Y", followerSubsystem.getPose().y());
        telemetry.addData("Nearest Hive Pose", followerSubsystem.getNearestHivePose());
        telemetry.update();
    }

    private void scheduleRobotCentricIfAnyJoystickIsMoved() {
        double deadZone = 0.05;

        boolean moved =
                Math.abs(gamepad1.left_stick_x) > deadZone ||
                        Math.abs(gamepad1.left_stick_y) > deadZone ||
                        Math.abs(gamepad1.right_stick_x) > deadZone ||
                        Math.abs(gamepad1.right_stick_y) > deadZone;

        if (moved) {
            new RobotCentricCommand(followerSubsystem).schedule(true);
        }
    }
}