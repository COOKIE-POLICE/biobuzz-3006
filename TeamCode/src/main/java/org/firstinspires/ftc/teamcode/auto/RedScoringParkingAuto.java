package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Preferences;


@Autonomous(name = "Red Scoring Parking Auto", group = "Parking")
public class RedScoringParkingAuto extends BaseParkingAuto {
    public RedScoringParkingAuto() {
        super(Preferences.StartingPoses.redScoring);
    }
}
