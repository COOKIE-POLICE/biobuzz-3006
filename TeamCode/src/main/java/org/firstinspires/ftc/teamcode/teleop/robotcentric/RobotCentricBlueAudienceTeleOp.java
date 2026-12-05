package org.firstinspires.ftc.teamcode.teleop.robotcentric;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.BaseTeleOp;
import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.RobotCentricCommand;


@TeleOp(name = "Robot Centric Blue Audience TeleOp", group = "Robot Centric")
public class RobotCentricBlueAudienceTeleOp extends BaseTeleOp {
    public RobotCentricBlueAudienceTeleOp() {
        super(
                Preferences.StartingPoses.blueAudience,
                Preferences.LaunchPoses.blueAudience,
                Preferences.LaunchPoses.blueScoring,
                RobotCentricCommand::new
        );
    }
}
