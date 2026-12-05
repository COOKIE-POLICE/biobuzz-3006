package org.firstinspires.ftc.teamcode.auto.pedroparking;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Preferences;


@Autonomous(name = "Pedro Parking Red Scoring Auto", group = "Pedro Parking")
public class PedroParkingRedScoringAuto extends PedroParkingBaseAuto {
    public PedroParkingRedScoringAuto() {
        super(Preferences.StartingPoses.redScoring);
    }
}
