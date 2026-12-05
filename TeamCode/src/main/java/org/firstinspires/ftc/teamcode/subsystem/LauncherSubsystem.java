
package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.TunedMotor;

public class LauncherSubsystem extends SubsystemBase {

    private final TunedMotor tunedMotor;

    private double targetTicks;
    private boolean running;

    public LauncherSubsystem(HardwareMap hardwareMap) {
        tunedMotor = new TunedMotor(
                hardwareMap,
                Preferences.DeviceNames.LAUNCHER,
                Preferences.launcherProportional, Preferences.launcherIntegral, Preferences.launcherDerivative, Preferences.launcherFeedforward
        );
        tunedMotor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    @Override
    public void periodic() {
        if (running) {
            tunedMotor.update(targetTicks);
        }
    }

    public void setTargetTicks(double targetTicks) {
        this.targetTicks = targetTicks;
    }

    public void start() {
        running = true;
    }

    public void stop() {
        running = false;
        tunedMotor.motor.setPower(0.0);
    }

    public double getTargetTicks() {
        return targetTicks;
    }

    public double getCurrentTicks() {
        return tunedMotor.getVelocity();
    }

    public double getError() {
        return tunedMotor.getError(targetTicks);
    }

    public double getPower() {
        return tunedMotor.getPower();
    }

    public boolean atSetPoint() {
        return tunedMotor.atSetPoint();
    }

    public boolean isRunning() {
        return running;
    }
}
