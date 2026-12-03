package org.firstinspires.ftc.teamcode.manualintegrationtests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.subsystem.LazySusanSubsystem;

@TeleOp(name = "Test Lazy Susan", group = "Manual Integration Tests")
public class TestLazySusan extends OpMode {

    private LazySusanSubsystem lazySusanSubsystem;

    @Override
    public void init() {
        telemetry = new MultipleTelemetry(
                telemetry,
                FtcDashboard.getInstance().getTelemetry()
        );

        lazySusanSubsystem = new LazySusanSubsystem(hardwareMap);

    }

    @Override
    public void loop() {
        lazySusanSubsystem.setTargetAngle(
                Preferences.LazySusan.targetAngle
        );
        lazySusanSubsystem.periodic();

        telemetry.addLine("=== Lazy Susan Test ===");

        telemetry.addData(
                "Target Angle",
                "%.2f degrees",
                Math.toDegrees(lazySusanSubsystem.getSetpoint())
        );

        telemetry.addData(
                "Current Angle",
                "%.2f degrees",
                Math.toDegrees(lazySusanSubsystem.getCurrentAngle())
        );
        telemetry.addData("asdfasdfa", Preferences.LazySusan.targetAngle);

        telemetry.addData(
                "Error",
                "%.2f degrees",
                Math.toDegrees(lazySusanSubsystem.getError())
        );

        telemetry.addData(
                "PID Output",
                "%.3f",
                lazySusanSubsystem.getOutput()
        );

        telemetry.addData(
                "At Setpoint",
                lazySusanSubsystem.atSetpoint()
        );

        telemetry.update();
    }

    @Override
    public void stop() {
        if (lazySusanSubsystem != null) {
            lazySusanSubsystem.stop();
        }
    }
}