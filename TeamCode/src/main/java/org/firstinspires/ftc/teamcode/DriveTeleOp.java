package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.util.List;
@TeleOp(name = "Drive", group = "TeleOp")
public class DriveTeleOp extends LinearOpMode {
    Robot robot = new Robot();
    int launcherCounter = 10;

    @Override
    public void runOpMode() throws InterruptedException {
        robot.initRobot(hardwareMap);
        waitForStart();
        while (opModeIsActive()) {

            //Driving Code
            double rotate = gamepad1.left_trigger - gamepad1.right_trigger;
            robot.driveTrain.fieldOrientedDrive(-gamepad1.left_stick_y, gamepad1.left_stick_x, -rotate);

            // AprilTag LED feedback
            //*LLResult result = robot.Limelight3A.getLatestResult();
            // robot.LEDSubsystem.setPattern(robot.LEDSubsystem.getAprilTagPattern(result));


            //Resetting the robot's orientation
            // if(gamepad1.start){
            //  robot.imu.resetYaw();
            // }
            if (gamepad2.y) {
                robot.intake.powerOnRamp();
            } else if (gamepad2.x) {
                robot.intake.powerOffRamp();

            }


            if (gamepad1.a) {
                robot.shooter.setVelocity(2850);
            } else if (gamepad1.b) {
                robot.shooter.setVelocity(0);
            }
            if (gamepad2.a) {
                robot.intake.powerOn();
            } else if (gamepad2.b) {
                robot.intake.powerOff();
            }

            if (gamepad2.dpad_up) {
                launcherCounter = 0;

            }
            robot.shooter.pollenGateOpenAndClose(launcherCounter);
            launcherCounter++;

            if (gamepad2.left_bumper) {
                robot.shooter.flowerUp();
            } else if (gamepad2.right_bumper) {
                robot.shooter.flowerDown();
            }
        }

    }
}
