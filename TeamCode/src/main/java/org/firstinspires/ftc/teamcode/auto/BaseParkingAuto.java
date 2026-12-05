package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.RunCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.pedroCommand.HoldPointCommand;
import com.pedropathing.paths.Path;
import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.commands.followersubsystem.GoToPoseCommand;
import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous(name = "Base Parking Auto", group = "Parking")
public class BaseParkingAuto extends CommandOpMode {
    private FollowerSubsystem followerSubsystem;
    private GamepadEx gamepad;

    private final Pose startingPose;
    /*
    You can assume this is the starting pose:
    public static Pose blueAudience = new Pose(77, 8, Math.toRadians(270));
     */

    public BaseParkingAuto(Pose startingPose) {
        this.startingPose = startingPose;
    }
    @Override
    public void preRun() {
        schedule(
                new GoToPoseCommand(followerSubsystem, followerSubsystem.getParkingPose())
        );

        /*
        You can assume this is the parking pose returned by followerSubsystem.getParkingPose()
        public static Pose blueAudience = new Pose(100.81, 34.7, Math.toRadians(90));
        */
    }

    @Override
    public void initialize() {
        gamepad = new GamepadEx(gamepad1);
        followerSubsystem = new FollowerSubsystem(hardwareMap, gamepad, startingPose);
    }

    @Override
    public void run() {
        super.run();
        followerSubsystem.update();
        telemetry.addData("Pose", followerSubsystem.getPose());
    }
}