
package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.Preferences;

public class IntakeSubsystem extends SubsystemBase {

    private final DcMotorEx intakeMotor;

    public IntakeSubsystem(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(
                DcMotorEx.class,
                Preferences.DeviceNames.INTAKE
        );

    }

    public void intake() {
        intakeMotor.setPower(1.0);
    }

    public void eject() {
        intakeMotor.setPower(-1.0);
    }

    public void stop() {
        intakeMotor.setPower(0.0);
    }

    public double getLeftPower() {
        return intakeMotor.getPower();
    }

    public double getRightPower() {
        return intakeMotor.getPower();
    }
}
