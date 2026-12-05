package org.firstinspires.ftc.teamcode.teleop.robotcentric;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.BaseTeleOp;
import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.RobotCentricCommand;


@TeleOp(name = "Robot Centric Red Scoring TeleOp", group = "Robot Centric")
public class RobotCentricRedScoringTeleOp extends BaseTeleOp {
    public RobotCentricRedScoringTeleOp() {
        super(
                Preferences.StartingPoses.redScoring,
                Preferences.LaunchPoses.redAudience,
                Preferences.LaunchPoses.redScoring,
                RobotCentricCommand::new
        );
    }
}
