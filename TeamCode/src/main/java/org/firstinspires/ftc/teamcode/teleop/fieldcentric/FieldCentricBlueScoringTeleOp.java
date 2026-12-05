package org.firstinspires.ftc.teamcode.teleop.fieldcentric;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.BaseTeleOp;
import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.FieldCentricCommand;


@TeleOp(name = "Field Centric Blue Scoring TeleOp", group = "Field Centric")
public class FieldCentricBlueScoringTeleOp extends BaseTeleOp {
    public FieldCentricBlueScoringTeleOp() {
        super(
                Preferences.StartingPoses.blueScoring,
                Preferences.LaunchPoses.blueAudience,
                Preferences.LaunchPoses.blueScoring,
                FieldCentricCommand::new
        );
    }
}
