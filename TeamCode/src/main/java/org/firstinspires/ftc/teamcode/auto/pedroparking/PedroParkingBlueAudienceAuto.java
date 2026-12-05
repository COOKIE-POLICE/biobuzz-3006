package org.firstinspires.ftc.teamcode.auto.pedroparking;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Preferences;


@Autonomous(name = "Pedro Parking Blue Audience Auto", group = "Pedro Parking")
public class PedroParkingBlueAudienceAuto extends PedroParkingBaseAuto {
    public PedroParkingBlueAudienceAuto() {
        super(Preferences.StartingPoses.blueAudience);
    }
}
