package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Preferences;


@Autonomous(name = "Red Audience Parking Auto", group = "Parking")
public class RedAudienceParkingAuto extends BaseParkingAuto {
    public RedAudienceParkingAuto() {
        super(Preferences.StartingPoses.redAudience);
    }
}
