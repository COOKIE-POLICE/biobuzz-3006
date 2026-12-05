
package org.firstinspires.ftc.teamcode.manualintegrationtests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Preferences;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@TeleOp(name = "Test Motor", group = "Manual Integration Tests")
public class TestMotor extends OpMode {

    private static final double POWER_INCREMENT = 0.1;

    private final List<String> motorNames = new ArrayList<>();
    private final List<DcMotorEx> motors = new ArrayList<>();

    private int currentMotorIndex;
    private double currentPower;

    private boolean lastDpadLeft;
    private boolean lastDpadRight;
    private boolean lastDpadUp;
    private boolean lastDpadDown;
    private boolean lastA;

    private DcMotorEx activeMotor;

    @Override
    public void init() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        for (Map.Entry<String, DcMotor> entry : hardwareMap.dcMotor.entrySet()) {
            String name = entry.getKey();
            DcMotorEx motor = hardwareMap.get(DcMotorEx.class, name);

            motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            motor.setPower(0.0);

            motorNames.add(name);
            motors.add(motor);
        }

        if (!motors.isEmpty()) {
            activeMotor = motors.get(0);
        }
    }

    @Override
    public void loop() {
        if (motors.isEmpty()) {
            telemetry.addLine("No motors detected");
            telemetry.update();
            return;
        }

        handleMotorSelection();

        activeMotor = motors.get(currentMotorIndex);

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

        activeMotor.setPower(currentPower);

        updateButtonStates();
        displayTelemetry();
    }

    private void handleMotorSelection() {
        if (gamepad1.dpad_left && !lastDpadLeft) {
            currentMotorIndex = Math.floorMod(
                    currentMotorIndex - 1,
                    motors.size()
            );
            syncPower();
        }

        if (gamepad1.dpad_right && !lastDpadRight) {
            currentMotorIndex = Math.floorMod(
                    currentMotorIndex + 1,
                    motors.size()
            );
            syncPower();
        }

        lastDpadLeft = gamepad1.dpad_left;
        lastDpadRight = gamepad1.dpad_right;
    }

    private void syncPower() {
        activeMotor = motors.get(currentMotorIndex);
        currentPower = activeMotor.getPower();
    }

    private void updateButtonStates() {
        lastDpadUp = gamepad1.dpad_up;
        lastDpadDown = gamepad1.dpad_down;
        lastA = gamepad1.a;
    }

    private void displayTelemetry() {
        telemetry.addData("This should change", Preferences.launcherProportional);
        telemetry.addData(
                "Active Motor",
                "%s (%d/%d)",
                motorNames.get(currentMotorIndex),
                currentMotorIndex + 1,
                motors.size()
        );

        telemetry.addLine();
        telemetry.addLine("=== Encoder Feedback ===");
        telemetry.addData("Encoder Position", activeMotor.getCurrentPosition());
        telemetry.addData(
                "Encoder Velocity",
                "%.2f ticks/sec",
                activeMotor.getVelocity()
        );

        telemetry.addLine();
        telemetry.addLine("=== Motor Output ===");
        telemetry.addData("Commanded Power", "%.2f", currentPower);
        telemetry.addData("Actual Power", "%.2f", activeMotor.getPower());

        telemetry.addLine();
        telemetry.addLine("=== Controls ===");
        telemetry.addLine("DPAD L/R: Change motor");
        telemetry.addLine("DPAD U/D: Power +/- 0.1");
        telemetry.addLine("Power Range: -1.0 to 1.0");
        telemetry.addLine("A: Stop motor");

        telemetry.update();
    }

    @Override
    public void stop() {
        for (DcMotorEx motor : motors) {
            motor.setPower(0.0);
        }
    }
}
