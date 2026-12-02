package org.firstinspires.ftc.teamcode.manualintegrationtests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.commands.RotateLazySusanTowardsNearestHive;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.RobotCentricCommand;
import org.firstinspires.ftc.teamcode.commands.pidfgraphingsubsystem.GraphPIDFCommand;
import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LazySusanSubsystem;

@TeleOp(name = "Test Lazy Susan Subsystem", group = "Manual Integration Tests")
public class TestLazySusanSubsystem extends CommandOpMode {
    GamepadEx gamepad = new GamepadEx(gamepad1);
    private FollowerSubsystem followerSubsystem;
    private LazySusanSubsystem lazySusanSubsystem;





    @Override
    public void preRun() {
        followerSubsystem.setDefaultCommand(new RobotCentricCommand(followerSubsystem));
        lazySusanSubsystem.setDefaultCommand(new RotateLazySusanTowardsNearestHive(lazySusanSubsystem, followerSubsystem));
    }

    @Override
    public void initialize() {
        followerSubsystem = new FollowerSubsystem(hardwareMap, gamepad);
        lazySusanSubsystem = new LazySusanSubsystem(hardwareMap, followerSubsystem);
    }

    @Override
    public void run() {
        telemetry.addData("Gamepad Left Stick X", gamepad1.left_stick_x);
        if (gamepad1.left_stick_x > 0) {
            lazySusanSubsystem.setPower(0.25);
        }
        else if (gamepad1.left_stick_x < 0) {
            lazySusanSubsystem.setPower(-0.25);
        }
        followerSubsystem.update();
    }
}