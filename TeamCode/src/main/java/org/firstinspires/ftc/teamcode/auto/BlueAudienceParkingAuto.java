package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Preferences;


@Autonomous(name = "Blue Audience Parking Auto", group = "Parking")
public class BlueAudienceParkingAuto extends BaseParkingAuto {
    public BlueAudienceParkingAuto() {
        super(Preferences.StartingPoses.blueAudience);
    }
}
