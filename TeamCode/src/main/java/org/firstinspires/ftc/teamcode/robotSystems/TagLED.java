/*package org.firstinspires.ftc.teamcode.robotSystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import java.util.List;
import java.util.Set;

@TeleOp(name = "Tag LED")
public class TagLED extends LinearOpMode {
    // TODO: replace with your four AprilTag IDs
    private static final Set<Integer> TARGET_TAGS = Set.of(1, 2, 3, 4);

    // REV Blinkin pattern values
    private static final double LED_GREEN = 0.77;
    private static final double LED_OFF = 0.99; // solid black

    private Limelight3A limelight;
    private Servo blinkin;

    @Override
    public void runOpMode() {
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        blinkin = hardwareMap.get(Servo.class, "blinkin");

        limelight.pipelineSwitch(0); // pipeline set up for AprilTags
        limelight.start();

        blinkin.setPosition(LED_OFF);

        waitForStart();

        while (opModeIsActive()) {
            boolean match = false;

            LLResult result = limelight.getLatestResult();
            if (result != null && result.isValid()) {
                List<LLResultTypes.FiducialResult> tags = result.getFiducialResults();
                for (LLResultTypes.FiducialResult tag : tags) {
                    if (TARGET_TAGS.contains(tag.getFiducialId())) {
                        match = true;
                        break;
                    }
                }
            }

            blinkin.setPosition(match ? LED_GREEN : LED_OFF);

            telemetry.addData("Tag match", match);
            telemetry.update();
        }

        limelight.stop();
    }
}*/