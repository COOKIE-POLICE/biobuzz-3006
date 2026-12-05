
package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.Preferences;

public class BlockerSubsystem extends SubsystemBase {

    private final Servo blocker;

    public BlockerSubsystem(HardwareMap hardwareMap) {
        blocker = hardwareMap.get(
                Servo.class,
                Preferences.DeviceNames.BLOCKER
        );
    }

    public void prevent() {
        blocker.setPosition(0.0);
    }

    public void admit() {
        blocker.setPosition(1.0);
    }

    public double getPosition() {
        return blocker.getPosition();
    }
}
