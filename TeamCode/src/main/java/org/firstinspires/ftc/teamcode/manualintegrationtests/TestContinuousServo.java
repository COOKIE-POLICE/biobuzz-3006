
package org.firstinspires.ftc.teamcode.manualintegrationtests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@TeleOp(name = "Test Continuous Servo", group = "Manual Integration Tests")
public class TestContinuousServo extends OpMode {

    private static final double POWER_INCREMENT = 0.1;

    private final List<String> servoNames = new ArrayList<>();
    private final List<CRServo> servos = new ArrayList<>();

    private int currentServoIndex;
    private double currentPower;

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

        for (Map.Entry<String, CRServo> entry : hardwareMap.crservo.entrySet()) {
            servoNames.add(entry.getKey());
            servos.add(entry.getValue());
        }

        if (!servos.isEmpty()) {
            currentPower = servos.get(0).getPower();
        }
    }

    @Override
    public void loop() {
        if (servos.isEmpty()) {
            telemetry.addLine("No continuous servos detected");
            telemetry.update();
            return;
        }

        handleServoSelection();

        CRServo active = servos.get(currentServoIndex);

        if (gamepad1.dpad_up && !lastDpadUp) {
            currentPower += POWER_INCREMENT;
        }

        if (gamepad1.dpad_down && !lastDpadDown) {
            currentPower -= POWER_INCREMENT;
        }

        if (gamepad1.a && !lastA) {
            currentPower = 0.0;
        }

        currentPower = Math.max(-1.0, Math.min(1.0, currentPower));

        active.setPower(currentPower);

        updateButtonStates();

        telemetry.addData(
                "Active Servo",
                "%s (%d/%d)",
                servoNames.get(currentServoIndex),
                currentServoIndex + 1,
                servos.size()
        );

        telemetry.addData("Commanded Power", "%.2f", currentPower);
        telemetry.addData("Reported Power", "%.2f", active.getPower());

        telemetry.addLine();
        telemetry.addLine("=== Controls ===");
        telemetry.addLine("DPAD L/R: Change servo");
        telemetry.addLine("DPAD U/D: Power +/- 0.1");
        telemetry.addLine("Power Range: -1.0 to 1.0");
        telemetry.addLine("A: Stop servo");
        telemetry.addLine("CRServo does not expose encoder feedback.");

        telemetry.update();
    }

    private void handleServoSelection() {
        if (gamepad1.dpad_left && !lastDpadLeft) {
            currentServoIndex = Math.floorMod(
                    currentServoIndex - 1,
                    servos.size()
            );
            currentPower = servos.get(currentServoIndex).getPower();
        }

        if (gamepad1.dpad_right && !lastDpadRight) {
            currentServoIndex = Math.floorMod(
                    currentServoIndex + 1,
                    servos.size()
            );
            currentPower = servos.get(currentServoIndex).getPower();
        }

        lastDpadLeft = gamepad1.dpad_left;
        lastDpadRight = gamepad1.dpad_right;
    }

    private void updateButtonStates() {
        lastDpadUp = gamepad1.dpad_up;
        lastDpadDown = gamepad1.dpad_down;
        lastA = gamepad1.a;
    }

    @Override
    public void stop() {
        for (CRServo servo : servos) {
            servo.setPower(0.0);
        }
    }
}
