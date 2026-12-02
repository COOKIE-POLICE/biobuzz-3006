package org.firstinspires.ftc.teamcode.manualintegrationtests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.intakesubsystem.IntakeEjectCommand;
import org.firstinspires.ftc.teamcode.commands.intakesubsystem.IntakeStartCommand;
import org.firstinspires.ftc.teamcode.commands.intakesubsystem.IntakeStopCommand;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;


@TeleOp(name = "Test Launcher Subsystem", group = "Manual Integration Tests")
public class TestIntakeSubsystem extends CommandOpMode {
    GamepadEx gamepad = new GamepadEx(gamepad1);
    private IntakeSubsystem intakeSubsystem;


    @Override
    public void preRun() {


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

    }

    @Override
    public void initialize() {

        intakeSubsystem = new IntakeSubsystem(hardwareMap);
    }
}