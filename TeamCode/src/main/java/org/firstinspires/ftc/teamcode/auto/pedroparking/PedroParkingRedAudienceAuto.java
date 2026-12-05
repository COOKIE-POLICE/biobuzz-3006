package org.firstinspires.ftc.teamcode.auto.pedroparking;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Preferences;


@Autonomous(name = "Pedro Parking Red Audience Auto", group = "Pedro Parking")
public class PedroParkingRedAudienceAuto extends PedroParkingBaseAuto {
    public PedroParkingRedAudienceAuto() {
        super(Preferences.StartingPoses.redAudience);
    }
}
