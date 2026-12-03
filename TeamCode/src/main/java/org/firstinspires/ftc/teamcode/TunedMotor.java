
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.controller.PIDFController;

public class TunedMotor {

    public final DcMotorEx motor;
    public final PIDFController controller;

    public TunedMotor(
            HardwareMap hardwareMap,
            String deviceName,
            double p,
            double i,
            double d,
            double f
    ) {
        motor = hardwareMap.get(DcMotorEx.class, deviceName);
        controller = new PIDFController(p, i, d, f);
    }

    public void update(double targetTicks) {
        double currentTicks = motor.getVelocity();

        double absoluteTarget = Math.abs(targetTicks);
        double absoluteCurrent = Math.abs(currentTicks);

        double direction = Math.signum(targetTicks);

        double output = controller.calculate(
                absoluteCurrent,
                absoluteTarget
        );

        motor.setPower(output * direction);
    }

    public void setPIDF(double p, double i, double d, double f) {
        controller.setPIDF(p, i, d, f);
    }

    public void setTolerance(double positionTolerance) {
        controller.setTolerance(positionTolerance);
    }

    public void setDirection(DcMotorSimple.Direction direction) {
        motor.setDirection(direction);
    }

    public double getVelocity() {
        return motor.getVelocity();
    }

    public double getError(double targetTicks) {
        return Math.abs(targetTicks) - Math.abs(getVelocity());
    }

    public double getPower() {
        return motor.getPower();
    }

    public boolean atSetPoint() {
        return controller.atSetPoint();
    }
}
