package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

// FTC Dashboard: 192.168.43.1:8080/dash
// Pedro Pathing: http://192.168.43.1:10158
// adb connect 192.168.43.1:5555

@Config
public class Preferences {

    // Goes to right in front of the hive, where the optimal shooting position is.
    public static GamepadKeys.Button launchButton = GamepadKeys.Button.RIGHT_BUMPER;
    public static GamepadKeys.Button blockButton = GamepadKeys.Button.A;
    public static GamepadKeys.Trigger intakeTrigger = GamepadKeys.Trigger.RIGHT_TRIGGER;
    public static GamepadKeys.Trigger ejectTrigger = GamepadKeys.Trigger.LEFT_TRIGGER;

    public static GamepadKeys.Button goToLaunchScoringPoseButton = GamepadKeys.Button.DPAD_UP;
    public static GamepadKeys.Button goToLaunchAudiencePoseButton = GamepadKeys.Button.DPAD_DOWN;

    public static class HivePoses {
        public static Pose redAudience = new Pose(57.75, 57);
        public static Pose redScoring = new Pose(57.75, 84.5);

        public static Pose blueAudience = new Pose(84, 55);
        public static Pose blueScoring = new Pose(84, 83);
    }

    public static class LaunchPoses {
        public static Pose redAudience = new Pose(56.0, 8.0, Math.toRadians(270));
        public static Pose redScoring = new Pose(56.0, 8.0, Math.toRadians(270));
        public static Pose blueAudience = new Pose(56.0, 8.0, Math.toRadians(270));

        public static Pose blueScoring = new Pose(56.0, 8.0, Math.toRadians(270));
    }



    public static class ParkingPoses {
        public static Pose blueAudience = new Pose(100.81, 34.7, Math.toRadians(90));

        public static Pose blueScoring = new Pose(130.57600849256897, 45.65265392781316, Math.toRadians(90));

        public static Pose redAudience = new Pose(9.805307855626337, 95.97377919320594, Math.toRadians(90));

        public static Pose redScoring = new Pose(9.805307855626337, 118.95626326963905, Math.toRadians(90));

    }

    public static class StartingPoses {
        public static Pose redAudience = new Pose(53, 8, Math.toRadians(270));


        public static Pose redScoring = new Pose(64.5, 133.5, Math.toRadians(90));

        public static Pose blueAudience = new Pose(77, 8, Math.toRadians(270));

        public static Pose blueScoring = new Pose(88.5, 133.5, Math.toRadians(90));
    }

    public static class Areas {
        public static Area audienceAreas = new Area(0, 0, 144, 72);
        public static Area scoringAreas = new Area(0, 72, 144, 72);
    }

    public static class AprilTagIdentifiers {
        public static int[] redAudience = new int[]{34, 35, 36, 37};
        public static int[] redScoring = new int[]{30, 31, 32, 33};

        public static int[] blueAudience = new int[]{38, 39, 40, 41};
        public static int[] blueScoring = new int[]{42, 43, 44, 45};
    }

    public static class LimelightPipelines {
        public static int redAudience = 0;
        public static int redScoring = 1;
        public static int blueAudience = 2;
        public static int blueScoring = 3;
    }

    public static class LimelightRollThresholds {
        public static double activeStart = 0;
        public static double activeEnd = 0;

        public static double inactiveStart = 0;
        public static double inactiveEnd = 0;
    }



    public static double launcherTargetTicks = 1500;
    public static double launcherProportional = 0.01;
    public static double launcherIntegral = 0;
    public static double launcherDerivative = 0;
    public static double launcherFeedforward = 0.00035;


    @Config

    public static class LazySusan {
        public static double proportional = 3.0;
        public static double integral = 0.0;
        public static double derivative = 0.0;
        public static double feedforward = 0.0;
        // Desired turret angle, in radians.
        public static double targetAngle = 0;
    }

    public static class DeviceNames {
        public static final String FRONT_RIGHT_MOTOR = "Front Right"; // Control Hub 1
        public static final String RIGHT_BACK_MOTOR = "Back Right"; // Control Hub 0
        public static final String LEFT_REAR_MOTOR = "Back Left"; // Expansion Hub 2
        public static final String LEFT_FRONT_MOTOR = "Front Left"; // Expansion Hub 3
        public static final String LEFT_LAZY_SUSAN = "Left Lazy Susan"; // Servo Hub 4
        public static final String LAUNCHER = "Launcher"; // Expansion Hub 1
        public static final String PINPOINT = "Pinpoint";
        public static final String LIMELIGHT = "Limelight";
        public static final String INTAKE = "Intake"; // Control Hub 2
        public static final String BLOCKER = "Blocker";
        public static final String LEFT_INDICATOR = "Left Indicator";
        public static final String RIGHT_LAZY_SUSAN = "Right Lazy Susan"; // Servo Hub 2

        public static final String LAZY_SUSAN_ENCODER = "Lazy Susan Encoder"; // Expansion Hub 0
        public static final String RIGHT_INDICATOR = "Right Indicator";
    }
}
