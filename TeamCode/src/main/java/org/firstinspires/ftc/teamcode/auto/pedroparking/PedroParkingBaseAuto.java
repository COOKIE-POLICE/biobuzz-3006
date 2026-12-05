package org.firstinspires.ftc.teamcode.auto.pedroparking;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.commands.followersubsystem.GoToPoseCommand;
import org.firstinspires.ftc.teamcode.subsystem.FollowerSubsystem;


@Disabled
@Autonomous(name = "Pedro Parking Base Auto", group = "Pedro Parking")
public class PedroParkingBaseAuto extends CommandOpMode {
    private FollowerSubsystem followerSubsystem;
    private GamepadEx gamepad;

    private final Pose startingPose;
    /*
    You can assume this is the starting pose:
    public static Pose blueAudience = new Pose(77, 8, Math.toRadians(270));
    */

    public PedroParkingBaseAuto(Pose startingPose) {
        this.startingPose = startingPose;
    }
    @Override
    public void preRun() {
        schedule(
                new GoToPoseCommand(followerSubsystem, followerSubsystem.getLaunchPose()),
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