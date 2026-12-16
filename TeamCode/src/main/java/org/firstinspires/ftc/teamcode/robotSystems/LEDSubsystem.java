package org.firstinspires.ftc.teamcode.robotSystems;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import java.util.List;


public class LEDSubsystem {
    public RevBlinkinLedDriver.BlinkinPattern getAprilTagPattern(LLResult result) {
        boolean sawTag = false;

        if (result != null && result.isValid()) {
            List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
            sawTag = fiducials != null && !fiducials.isEmpty();
            for (LLResultTypes.FiducialResult tag : fiducials) {
                int id = tag.getFiducialId();
                if (id == 20 || id == 21 || id == 22 || id == 23) {
                    sawTag = true;
                    break;
                }
            }
        }


        return sawTag
                ? RevBlinkinLedDriver.BlinkinPattern.GREEN
                : RevBlinkinLedDriver.BlinkinPattern.BLACK;
    }


    public void setPattern(RevBlinkinLedDriver.BlinkinPattern pattern) {
        if (blinkinLedDriver != null && pattern != null) {
            blinkinLedDriver.setPattern(pattern);
        }
    }


    private final RevBlinkinLedDriver blinkinLedDriver;

    public LEDSubsystem(RobotHardware hardware) {
        blinkinLedDriver = hardware.getBlinkin();
        if (blinkinLedDriver != null) {
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.RAINBOW_RAINBOW_PALETTE);
        }
    }

    public void setRed() {
        if (blinkinLedDriver != null) {
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.SHOT_RED);
        }
    }

    public void setBlue() {
        if (blinkinLedDriver != null) {
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.SHOT_BLUE);
        }
    }

    public void setOff() {
        if (blinkinLedDriver != null) {
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.BLACK);
        }
    }

    public void setLaunch() {
        if (blinkinLedDriver != null) {
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.RAINBOW_OCEAN_PALETTE);
        }
    }
}