
package org.firstinspires.ftc.teamcode.manualintegrationtests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@TeleOp(name = "Test Servo", group = "Manual Integration Tests")
public class TestServo extends OpMode {

    private static final double POSITION_INCREMENT = 0.1;

    private final List<String> servoNames = new ArrayList<>();
    private final List<Servo> servos = new ArrayList<>();

    private int currentIndex;
    private double currentPosition = 0.5;

    private boolean lastDpadLeft;
    private boolean lastDpadRight;
    private boolean lastDpadUp;
    private boolean lastDpadDown;
    private boolean lastA;

    @Override
    public void init() {
        telemetry = new MultipleTelemetry(
                telemetry,
                FtcDashboard.getInstance().getTelemetry()
        );

        for (Map.Entry<String, Servo> entry : hardwareMap.servo.entrySet()) {
            servoNames.add(entry.getKey());
            servos.add(entry.getValue());
        }

        if (!servos.isEmpty()) {
            currentPosition = servos.get(0).getPosition();
        }
    }

    @Override
    public void loop() {
        if (servos.isEmpty()) {
            telemetry.addLine("No servos detected");
            telemetry.update();
            return;
        }

        handleServoSelection();

        Servo active = servos.get(currentIndex);

        if (gamepad1.dpad_up && !lastDpadUp) {
            currentPosition += POSITION_INCREMENT;
        }

        if (gamepad1.dpad_down && !lastDpadDown) {
            currentPosition -= POSITION_INCREMENT;
        }

        if (gamepad1.a && !lastA) {
            currentPosition = 0.5;
        }

        currentPosition = Math.max(0.0, Math.min(1.0, currentPosition));

        active.setPosition(currentPosition);

        updateButtonStates();

        telemetry.addData(
                "Active Servo",
                "%s (%d/%d)",
                servoNames.get(currentIndex),
                currentIndex + 1,
                servos.size()
        );

        telemetry.addData("Commanded Position", "%.2f", currentPosition);
        telemetry.addData("Reported Position", "%.2f", active.getPosition());

        telemetry.addLine();
        telemetry.addLine("=== Controls ===");
        telemetry.addLine("DPAD L/R: Change servo");
        telemetry.addLine("DPAD U/D: Position +/- 0.1");
        telemetry.addLine("Position Range: 0.0 to 1.0");
        telemetry.addLine("A: Reset to 0.5");

        telemetry.update();
    }

    private void handleServoSelection() {
        if (gamepad1.dpad_left && !lastDpadLeft) {
            currentIndex = Math.floorMod(currentIndex - 1, servos.size());
            currentPosition = servos.get(currentIndex).getPosition();
        }

        if (gamepad1.dpad_right && !lastDpadRight) {
            currentIndex = Math.floorMod(currentIndex + 1, servos.size());
            currentPosition = servos.get(currentIndex).getPosition();
        }

        lastDpadLeft = gamepad1.dpad_left;
        lastDpadRight = gamepad1.dpad_right;
    }

    private void updateButtonStates() {
        lastDpadUp = gamepad1.dpad_up;
        lastDpadDown = gamepad1.dpad_down;
        lastA = gamepad1.a;
    }
}
