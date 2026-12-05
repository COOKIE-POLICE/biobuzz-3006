package org.firstinspires.ftc.teamcode.teleop.fieldcentric;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.BaseTeleOp;
import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.FieldCentricCommand;


@TeleOp(name = "Field Centric Blue Audience TeleOp", group = "Field Centric")
public class FieldCentricBlueAudienceTeleOp extends BaseTeleOp {
    public FieldCentricBlueAudienceTeleOp() {
        super(
                Preferences.StartingPoses.blueAudience,
                Preferences.LaunchPoses.blueAudience,
                Preferences.LaunchPoses.blueScoring,
                FieldCentricCommand::new
        );
    }
}
