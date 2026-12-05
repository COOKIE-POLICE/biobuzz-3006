package org.firstinspires.ftc.teamcode.teleop.robotcentric;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.BaseTeleOp;
import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.RobotCentricCommand;


@TeleOp(name = "Robot Centric Red Audience TeleOp", group = "Robot Centric")
public class RobotCentricRedAudienceTeleOp extends BaseTeleOp {

    public RobotCentricRedAudienceTeleOp() {
        super(
                Preferences.StartingPoses.redAudience,
                Preferences.LaunchPoses.redAudience,
                Preferences.LaunchPoses.redScoring,
                RobotCentricCommand::new
        );
    }
}
