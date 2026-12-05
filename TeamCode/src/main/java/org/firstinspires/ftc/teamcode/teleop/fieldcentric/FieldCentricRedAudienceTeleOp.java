package org.firstinspires.ftc.teamcode.teleop.fieldcentric;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.BaseTeleOp;
import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.FieldCentricCommand;


@TeleOp(name = "Field Centric Red Audience TeleOp", group = "Field Centric")
public class FieldCentricRedAudienceTeleOp extends BaseTeleOp {
    public FieldCentricRedAudienceTeleOp() {
        super(
                Preferences.StartingPoses.redAudience,
                Preferences.LaunchPoses.redAudience,
                Preferences.LaunchPoses.redScoring,
                FieldCentricCommand::new
        );
    }
}
