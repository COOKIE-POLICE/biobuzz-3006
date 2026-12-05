package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Preferences;


@Autonomous(name = "Blue Scoring Parking Auto", group = "Parking")
public class BlueScoringParkingAuto extends BaseParkingAuto {
    public BlueScoringParkingAuto() {
        super(Preferences.StartingPoses.blueScoring);
    }
}
