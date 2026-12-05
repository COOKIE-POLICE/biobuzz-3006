
package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.Preferences;

public class LazySusanSubsystem extends SubsystemBase {

    private static final double ZERO_OFFSET = Math.toRadians(0.0);

    private static final double TICKS_PER_REV = 8192.0;
    private static final double SERVO_REVS_PER_OUTPUT_REV = 3.0;

    private static final double RADIANS_PER_TICK =
            (2.0 * Math.PI) /
                    (TICKS_PER_REV * SERVO_REVS_PER_OUTPUT_REV);

    private static final double ENCODER_DIRECTION = 1.0;
    private static final double OUTPUT_DIRECTION = 1.0;

    private static final double MAX_POWER = 0.7;
    private static final double ANGLE_TOLERANCE = Math.toRadians(1.0);

    private final CRServo leftLazySusan;
    private final CRServo rightLazySusan;

    private final MotorEx lazySusanEncoder;
    private final PIDFController controller;

    private double setpoint;
    private double output;

    private double previousP;
    private double previousI;
    private double previousD;
    private double previousF;

    public LazySusanSubsystem(HardwareMap hardwareMap) {

        leftLazySusan = hardwareMap.get(
                CRServo.class,
                Preferences.DeviceNames.LEFT_LAZY_SUSAN
                              );
        leftLazySusan.setDirection(DcMotorSimple.Direction.REVERSE);

        rightLazySusan = hardwareMap.get(
                CRServo.class,
                Preferences.DeviceNames.RIGHT_LAZY_SUSAN
        );

        lazySusanEncoder = new MotorEx(
                hardwareMap,
                Preferences.DeviceNames.LAZY_SUSAN_ENCODER
        );

        controller = new PIDFController(
                Preferences.LazySusan.proportional,
                Preferences.LazySusan.integral,
                Preferences.LazySusan.derivative,
                Preferences.LazySusan.feedforward
        );
        lazySusanEncoder.stopAndResetEncoder();

        previousP = Preferences.LazySusan.proportional;
        previousI = Preferences.LazySusan.integral;
        previousD = Preferences.LazySusan.derivative;
        previousF = Preferences.LazySusan.feedforward;

        controller.setTolerance(ANGLE_TOLERANCE);
    }

    private static double wrapRadians(double angle) {
        return Math.atan2(
                Math.sin(angle),
                Math.cos(angle)
        );
    }

    private void updatePIDFCoefficients() {

        if (previousP != Preferences.LazySusan.proportional) {
            controller.setP(Preferences.LazySusan.proportional);
            previousP = Preferences.LazySusan.proportional;
        }

        if (previousI != Preferences.LazySusan.integral) {
            controller.setI(Preferences.LazySusan.integral);
            previousI = Preferences.LazySusan.integral;
        }

        if (previousD != Preferences.LazySusan.derivative) {
            controller.setD(Preferences.LazySusan.derivative);
            previousD = Preferences.LazySusan.derivative;
        }

        if (previousF != Preferences.LazySusan.feedforward) {
            controller.setF(Preferences.LazySusan.feedforward);
            previousF = Preferences.LazySusan.feedforward;
        }
    }

    @Override
    public void periodic() {
        updatePIDFCoefficients();

        output = controller.calculate(getError(), 0.0);

        output *= OUTPUT_DIRECTION;
        output = Range.clip(output, -MAX_POWER, MAX_POWER);

        setPower(output);
    }

    public void setTargetAngle(double angle) {
        setpoint = wrapRadians(angle);
    }

    public double getCurrentAngle() {
        double encoderAngle =
                lazySusanEncoder.getCurrentPosition()
                        * ENCODER_DIRECTION
                        * RADIANS_PER_TICK;

        return wrapRadians(encoderAngle + ZERO_OFFSET);
    }

    public double getSetpoint() {
        return setpoint;
    }

    public double getError() {
        return wrapRadians(setpoint - getCurrentAngle());
    }

    public double getOutput() {
        return output;
    }

    public boolean atSetpoint() {
        return Math.abs(getError()) <= ANGLE_TOLERANCE;
    }

    public void setPower(double power) {
        leftLazySusan.setPower(-power);
        rightLazySusan.setPower(-power);
    }

    public void stop() {
        output = 0.0;
        setPower(0.0);
    }
}
