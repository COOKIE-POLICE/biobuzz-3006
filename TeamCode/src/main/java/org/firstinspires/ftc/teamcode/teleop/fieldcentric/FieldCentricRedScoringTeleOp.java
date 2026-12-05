package org.firstinspires.ftc.teamcode.teleop.fieldcentric;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.BaseTeleOp;
import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.FieldCentricCommand;


@TeleOp(name = "Field Centric Red Scoring TeleOp", group = "Field Centric")
public class FieldCentricRedScoringTeleOp extends BaseTeleOp {
    public FieldCentricRedScoringTeleOp() {
        super(
                Preferences.StartingPoses.redScoring,
                Preferences.LaunchPoses.redAudience,
                Preferences.LaunchPoses.redScoring,
                FieldCentricCommand::new
        );
    }
}
