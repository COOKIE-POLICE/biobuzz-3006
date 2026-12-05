package org.firstinspires.ftc.teamcode.teleop.robotcentric;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.BaseTeleOp;
import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.RobotCentricCommand;


@TeleOp(name = "Robot Centric Blue Scoring TeleOp", group = "Robot Centric")
public class RobotCentricBlueScoringTeleOp extends BaseTeleOp {

    public RobotCentricBlueScoringTeleOp() {
        super(
                Preferences.StartingPoses.blueScoring,
                Preferences.LaunchPoses.blueAudience,
                Preferences.LaunchPoses.blueScoring,
                RobotCentricCommand::new
        );
    }
}
