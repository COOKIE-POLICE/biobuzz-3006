package org.firstinspires.ftc.teamcode.auto.pedroparking;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Preferences;


@Autonomous(name = "Pedro Parking Blue Scoring Auto", group = "Pedro Parking")
public class PedroParkingBlueScoringAuto extends PedroParkingBaseAuto {
    public PedroParkingBlueScoringAuto() {
        super(Preferences.StartingPoses.blueScoring);
    }
}
