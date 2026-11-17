package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.Preferences;

public class LazySusanSubsystem extends SubsystemBase {

    private static final double ZERO_OFFSET = Math.toRadians(90.0);

    private static final double TICKS_PER_REV = 8192.0;
    private static final double SERVO_REVS_PER_OUTPUT_REV = 3.0;

    private static final double RADIANS_PER_TICK =
            (2.0 * Math.PI) /
                    (TICKS_PER_REV * SERVO_REVS_PER_OUTPUT_REV);
    private static final double ENCODER_DIRECTION = 1.0;


    private final CRServo leftLazySusan;
    private final CRServo rightLazySusan;

    private final MotorEx lazySusanEncoder;

    public LazySusanSubsystem(
            HardwareMap hardwareMap,
            FollowerSubsystem followerSubsystem
    ) {
        leftLazySusan = hardwareMap.get(
                CRServo.class,
                Preferences.DeviceNames.LEFT_LAZY_SUSAN
        );

        rightLazySusan = hardwareMap.get(
                CRServo.class,
                Preferences.DeviceNames.RIGHT_LAZY_SUSAN
        );

        lazySusanEncoder = new MotorEx(
                hardwareMap,
                Preferences.DeviceNames.LAZY_SUSAN_ENCODER
        );


        // rightLazySusan.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    private static double wrapRadians(double angle) {
        return Math.atan2(
                Math.sin(angle),
                Math.cos(angle)
        );
    }

    public double getCurrentAngle() {
        double encoderAngle =
                lazySusanEncoder.getCurrentPosition()
                        * ENCODER_DIRECTION
                        * RADIANS_PER_TICK;

        return wrapRadians(encoderAngle + ZERO_OFFSET);
    }

    public void setPower(double power) {
        leftLazySusan.setPower(power);
        // rightLazySusan.setPower(power);
    }
}
