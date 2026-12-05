package org.firstinspires.ftc.teamcode.commands.followersubsystem;

import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.Paths;
import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;

public class GoToPoseCommand extends FollowPathCommand {
    private final FollowerSubsystem followerSubsystem;

    public GoToPoseCommand(FollowerSubsystem followerSubsystem, Pose pose) {
        super(
                followerSubsystem.follower,
                line(followerSubsystem.follower.pose(), pose)
                        .linear(followerSubsystem.follower.pose(), pose),
                true,
                0.5
        );
        addRequirements(followerSubsystem);
        this.followerSubsystem = followerSubsystem;
    }
    @Override
    public void end(boolean interrupted) {
        followerSubsystem.stop();

    }
}
