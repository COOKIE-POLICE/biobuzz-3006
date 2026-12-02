package org.firstinspires.ftc.teamcode.manualintegrationtests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.launchersubsystem.LauncherStartCommand;
import org.firstinspires.ftc.teamcode.commands.launchersubsystem.LauncherStopCommand;
import org.firstinspires.ftc.teamcode.commands.launchersubsystem.TargetVelocityCalculationStrategy;
import org.firstinspires.ftc.teamcode.commands.pidfgraphingsubsystem.GraphPIDFCommand;
import org.firstinspires.ftc.teamcode.subsystem.IndicatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LauncherSubsystem;

@TeleOp(name = "Test Launcher Subsystem", group = "Manual Integration Tests")
public class TestLauncherSubsystem extends CommandOpMode {
    GamepadEx gamepad = new GamepadEx(gamepad1);
    private LauncherSubsystem launcherSubsystem;
    private IndicatorSubsystem indicatorSubsystem;
    @Override
    public void preRun() {
        gamepad.getGamepadButton(Preferences.launchButton)
                .toggleWhenPressed(
                        new LauncherStartCommand(launcherSubsystem, TargetVelocityCalculationStrategy.Preferences),
                        new LauncherStopCommand(launcherSubsystem)
                );



        Trigger atLauncherSetPoint = new Trigger(() -> launcherSubsystem.atSetPoint());

        atLauncherSetPoint
                .whileActiveContinuous(new InstantCommand(() -> indicatorSubsystem.turnGreen(), indicatorSubsystem));

        atLauncherSetPoint
                .negate()
                .whileActiveContinuous(new InstantCommand(() -> indicatorSubsystem.turnRed(), indicatorSubsystem));
    }

    @Override
    public void initialize() {
        launcherSubsystem = new LauncherSubsystem(hardwareMap);
        indicatorSubsystem = new IndicatorSubsystem(hardwareMap);
    }
}