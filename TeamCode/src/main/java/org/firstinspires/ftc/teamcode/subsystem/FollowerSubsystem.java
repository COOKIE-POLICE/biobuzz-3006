package org.firstinspires.ftc.teamcode.subsystem;


// This follower subsystem was created cuz if so I can take advantage of command requirements.
// This way in TeleOp I can interrupt auto pathing with joystick and vice versa.

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.localization.Localizer;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.Quadrant;
import org.firstinspires.ftc.teamcode.pedro.Constants;


public class FollowerSubsystem extends SubsystemBase {

    public final Follower follower;
    private final GamepadEx gamepad;

    private final Pose startingPose;
    public FollowerSubsystem(HardwareMap hardwareMap, GamepadEx gamepad, Pose startingPose) {
        this.follower = Constants.create(hardwareMap);
        this.gamepad = gamepad;
        this.startingPose = startingPose;
        follower.setPose(startingPose);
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
                gamepad.getLeftY(),
                -gamepad.getLeftX(),
                -gamepad.getRightX()
        );
    }

    public void fieldCentric() {
        DrivePowers powers = ManualDrive.fieldCentric(
                gamepad.getLeftY(),
                -gamepad.getLeftX(),
                -gamepad.getRightX(),
                follower.pose().heading()
        );
        ManualDrive.driveOrHold(follower, powers);
    }


    public Pose getParkingPose() {
        if (startingPose == Preferences.StartingPoses.blueAudience) {
            return Preferences.ParkingPoses.blueAudience;
        }
        else if (startingPose == Preferences.StartingPoses.blueScoring) {
            return Preferences.ParkingPoses.blueScoring;
        }
        else if (startingPose == Preferences.StartingPoses.redAudience) {
            return Preferences.ParkingPoses.redAudience;
        }
        else if (startingPose == Preferences.StartingPoses.redScoring) {
            return Preferences.ParkingPoses.redScoring;
        }
        return new Pose(0, 0);
    }

    public Pose getAudienceHivePose() {
        if (startingPose == Preferences.StartingPoses.blueAudience) {
            return Preferences.HivePoses.blueAudience;
        }
        else if (startingPose == Preferences.StartingPoses.blueScoring) {
            return Preferences.HivePoses.blueAudience;
        }
        else if (startingPose == Preferences.StartingPoses.redAudience) {
            return Preferences.HivePoses.redAudience;
        }
        else if (startingPose == Preferences.StartingPoses.redScoring) {
            return Preferences.HivePoses.redAudience;
        }
        return new Pose(0, 0);
    }

    public Pose getScoringHivePose() {
        if (startingPose == Preferences.StartingPoses.blueAudience) {
            return Preferences.HivePoses.blueScoring;
        }
        else if (startingPose == Preferences.StartingPoses.blueScoring) {
            return Preferences.HivePoses.blueScoring;
        }
        else if (startingPose == Preferences.StartingPoses.redAudience) {
            return Preferences.HivePoses.redScoring;
        }
        else if (startingPose == Preferences.StartingPoses.redScoring) {
            return Preferences.HivePoses.redScoring;
        }
        return new Pose(0, 0);
    }

    public Pose getScoringLaunchPose() {
        if (startingPose == Preferences.StartingPoses.blueAudience) {
            return Preferences.LaunchPoses.blueScoring;
        }
        else if (startingPose == Preferences.StartingPoses.blueScoring) {
            return Preferences.LaunchPoses.blueScoring;
        }
        else if (startingPose == Preferences.StartingPoses.redAudience) {
            return Preferences.LaunchPoses.redScoring;
        }
        else if (startingPose == Preferences.StartingPoses.redScoring) {
            return Preferences.LaunchPoses.redScoring;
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
        if (startingPose == Preferences.StartingPoses.blueAudience) {
            return Preferences.LaunchPoses.blueAudience;
        }
        else if (startingPose == Preferences.StartingPoses.blueScoring) {
            return Preferences.LaunchPoses.blueAudience;
        }
        else if (startingPose == Preferences.StartingPoses.redAudience) {
            return Preferences.LaunchPoses.redAudience;
        }
        else if (startingPose == Preferences.StartingPoses.redScoring) {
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
    public Localizer localizer() {
        return follower.localizer;
    }
}
