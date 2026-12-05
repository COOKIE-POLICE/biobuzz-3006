
package org.firstinspires.ftc.teamcode.subsystem;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.localization.Localizer;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.Preferences;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class FollowerSubsystem extends SubsystemBase {

    public final Follower follower;
    private final GamepadEx gamepad;
    private final Pose startingPose;

    public FollowerSubsystem(
            HardwareMap hardwareMap,
            GamepadEx gamepad,
            Pose startingPose
    ) {
        if (hardwareMap == null) {
            throw new IllegalArgumentException("HardwareMap cannot be null");
        }

        if (gamepad == null) {
            throw new IllegalArgumentException("Gamepad cannot be null");
        }

        validateStartingPose(startingPose);

        this.follower = Constants.create(hardwareMap);
        this.gamepad = gamepad;
        this.startingPose = startingPose;

        follower.setPose(startingPose);
    }

    private void validateStartingPose(Pose pose) {
        if (pose == null) {
            throw new IllegalArgumentException("Starting pose cannot be null");
        }

        if (pose != Preferences.StartingPoses.blueAudience
                && pose != Preferences.StartingPoses.blueScoring
                && pose != Preferences.StartingPoses.redAudience
                && pose != Preferences.StartingPoses.redScoring) {

            throw new IllegalArgumentException(
                    "Invalid starting pose: " + pose
            );
        }
    }

    public Pose getPose() {
        return follower.pose();
    }

    public double getDistance(Pose from, Pose to) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Poses cannot be null");
        }

        double differenceY = to.y() - from.y();
        double differenceX = to.x() - from.x();

        return Math.hypot(differenceX, differenceY);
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

    public void stop() {
        follower.stop();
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

    public boolean isManualMode() {
        return follower.manual();
    }

    public Pose getParkingPose() {
        if (startingPose == Preferences.StartingPoses.blueAudience) {
            return Preferences.ParkingPoses.blueAudience;
        } else if (startingPose == Preferences.StartingPoses.blueScoring) {
            return Preferences.ParkingPoses.blueScoring;
        } else if (startingPose == Preferences.StartingPoses.redAudience) {
            return Preferences.ParkingPoses.redAudience;
        } else if (startingPose == Preferences.StartingPoses.redScoring) {
            return Preferences.ParkingPoses.redScoring;
        }

        throw new IllegalStateException("Unsupported starting pose in getParkingPose()");
    }

    public Pose getAudienceHivePose() {
        if (startingPose == Preferences.StartingPoses.blueAudience
                || startingPose == Preferences.StartingPoses.blueScoring) {
            return Preferences.HivePoses.blueAudience;
        } else if (startingPose == Preferences.StartingPoses.redAudience
                || startingPose == Preferences.StartingPoses.redScoring) {
            return Preferences.HivePoses.redAudience;
        }

        throw new IllegalStateException("Unsupported starting pose in getAudienceHivePose()");
    }

    public Pose getScoringHivePose() {
        if (startingPose == Preferences.StartingPoses.blueAudience
                || startingPose == Preferences.StartingPoses.blueScoring) {
            return Preferences.HivePoses.blueScoring;
        } else if (startingPose == Preferences.StartingPoses.redAudience
                || startingPose == Preferences.StartingPoses.redScoring) {
            return Preferences.HivePoses.redScoring;
        }

        throw new IllegalStateException("Unsupported starting pose in getScoringHivePose()");
    }

    public Pose getScoringLaunchPose() {
        if (startingPose == Preferences.StartingPoses.blueAudience
                || startingPose == Preferences.StartingPoses.blueScoring) {
            return Preferences.LaunchPoses.blueScoring;
        } else if (startingPose == Preferences.StartingPoses.redAudience
                || startingPose == Preferences.StartingPoses.redScoring) {
            return Preferences.LaunchPoses.redScoring;
        }

        throw new IllegalStateException("Unsupported starting pose in getScoringLaunchPose()");
    }

    public double angleTo(Pose pose) {
        if (pose == null) {
            throw new IllegalArgumentException("Target pose cannot be null");
        }

        return Math.atan2(
                pose.y() - getPose().y(),
                pose.x() - getPose().x()
        );
    }

    public Pose getAudienceLaunchPose() {
        if (startingPose == Preferences.StartingPoses.blueAudience
                || startingPose == Preferences.StartingPoses.blueScoring) {
            return Preferences.LaunchPoses.blueAudience;
        } else if (startingPose == Preferences.StartingPoses.redAudience
                || startingPose == Preferences.StartingPoses.redScoring) {
            return Preferences.LaunchPoses.redAudience;
        }

        throw new IllegalStateException("Unsupported starting pose in getAudienceLaunchPose()");
    }

    public Pose getNearestHivePose() {
        Pose currentPose = getPose();

        Pose scoringHivePose = getScoringHivePose();
        Pose audienceHivePose = getAudienceHivePose();

        double distanceToScoringHive =
                getDistance(scoringHivePose, currentPose);

        double distanceToAudienceHive =
                getDistance(audienceHivePose, currentPose);

        if (distanceToScoringHive < distanceToAudienceHive) {
            return scoringHivePose;
        }

        return audienceHivePose;
    }

    public Pose getLaunchPose() {
        Pose currentPose = getPose();

        double distanceToScoringLaunch =
                getDistance(getScoringLaunchPose(), currentPose);

        double distanceToAudienceLaunch =
                getDistance(getAudienceLaunchPose(), currentPose);

        if (distanceToScoringLaunch < distanceToAudienceLaunch) {
            return getScoringLaunchPose();
        }

        return getAudienceLaunchPose();
    }

    public Localizer localizer() {
        return follower.localizer;
    }
}
