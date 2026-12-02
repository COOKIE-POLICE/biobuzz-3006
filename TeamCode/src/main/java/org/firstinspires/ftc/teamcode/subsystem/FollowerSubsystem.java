package org.firstinspires.ftc.teamcode.subsystem;


// This follower subsystem was created cuz if so I can take advantage of command requirements.
// This way in TeleOp I can interrupt auto pathing with joystick and vice versa.

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.Quadrant;
import org.firstinspires.ftc.teamcode.Side;
import org.firstinspires.ftc.teamcode.pedro.Constants;


public class FollowerSubsystem extends SubsystemBase {

    public final Follower follower;
    private final GamepadEx gamepad;
    private Quadrant startingQuadrant;
    public FollowerSubsystem(HardwareMap hardwareMap, GamepadEx gamepad) {
        this.follower = Constants.create(hardwareMap);
        this.gamepad = gamepad;
    }

    public Pose getPose() {
        return follower.pose();
    }

    public double getDistance(Pose from, Pose to) {
        double difference_y = to.y() - from.y();
        double difference_x = to.x() - from.x();
        return Math.hypot(difference_x, difference_y);
    }

    public void update() {
        follower.update();
    }

    public void robotCentric() {
        ManualDrive.driveOrHold(
                follower,
                -gamepad.getLeftY(),
                gamepad.getLeftX(),
                gamepad.getRightX()
        );
    }

    public void fieldCentric() {
        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad.getLeftY(),
                gamepad.getLeftX(),
                gamepad.getRightX(),
                follower.pose().heading()
        );
        ManualDrive.driveOrHold(follower, powers);
    }

    public Pose getAudienceHivePose() {
        switch (startingQuadrant) {
            case RedScoring:
                return Preferences.HivePoses.redAudience;
            case RedAudience:
                return Preferences.HivePoses.redAudience;
            case BlueAudience:
                return Preferences.HivePoses.blueAudience;
            case BlueScoring:
                return Preferences.HivePoses.blueAudience;
        }
        return new Pose(0, 0);
    }

    public Pose getScoringHivePose() {
        switch (startingQuadrant) {
            case BlueScoring:
                return Preferences.HivePoses.blueScoring;
            case BlueAudience:
                return Preferences.HivePoses.blueScoring;
            case RedScoring:
                return Preferences.HivePoses.redScoring;
            case RedAudience:
                return Preferences.HivePoses.redScoring;
        }
        return new Pose(0, 0);
    }

    public Pose getScoringLaunchPose() {
        switch (startingQuadrant) {
            case RedAudience:
                return Preferences.LaunchPoses.redScoring;
            case RedScoring:
                return Preferences.LaunchPoses.redScoring;
            case BlueScoring:
                return Preferences.LaunchPoses.blueScoring;
            case BlueAudience:
                return Preferences.LaunchPoses.blueScoring;
        }
        return new Pose(0, 0);
    }
    public double angleTo(Pose pose) {
        return Math.atan2(
                pose.y() - getPose().y(),
                pose.x() - getPose().x()
        );
    }

    public Pose getAudienceLaunchPose() {
        switch (startingQuadrant) {
            case BlueAudience:
                return Preferences.LaunchPoses.blueAudience;
            case BlueScoring:
                return Preferences.LaunchPoses.blueAudience;
            case RedScoring:
                return Preferences.LaunchPoses.redAudience;
            case RedAudience:
                return Preferences.LaunchPoses.redAudience;
        }
        return new Pose(0, 0);
    }
    public Pose getNearestHivePose() {
        Pose currentPose = getPose();
        Pose scoringHivePose = getScoringHivePose();
        Pose audienceHivePose = getAudienceHivePose();
        double distanceToScoringLaunchPose = getDistance(scoringHivePose, currentPose);
        double distanceToAudienceLaunchPose = getDistance(audienceHivePose, currentPose);
        Pose hivePose;
        if (distanceToScoringLaunchPose < distanceToAudienceLaunchPose) {
            hivePose = scoringHivePose;
        }
        else {
            hivePose = audienceHivePose;
        }
        return hivePose;
    }
}
