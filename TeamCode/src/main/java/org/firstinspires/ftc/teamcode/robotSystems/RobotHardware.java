package org.firstinspires.ftc.teamcode.robotSystems;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

/**
 * This class is where we identify the physical components of the robot
 * Think of this as your "wiring diagram in code".
 * It knows:
 *      What components exist (motors, servos, sensors)
 *      What their names are in the configuration
 *      How to initialize them safely
 * But it doesn’t know what to do with them.
 *
 */

public class RobotHardware {

    HardwareMap hwMap = null; //TODO Can we get rid of this variable, is it used outside the the constructor?

    private DcMotor leftFront = null;
    private DcMotor rightFront = null;
    private DcMotor leftBack = null;
    private DcMotor rightBack = null;

    private DcMotorEx launcherRight = null;
    private Servo rightGate = null;

    private DcMotorEx launcherLeft = null;
    private Servo leftGate = null;

    private Servo flowerLeft = null;
    private Servo flowerRight = null;

    private CRServo ramp = null;
    private DcMotor intake = null;

    private IMU imu = null;

    private Limelight3A camera = null;

    private RevBlinkinLedDriver blinkin = null;

    public static final double M_TO_IN = 39.3701;
    public static final double DESIRED_DISTANCE_IN = 50.0;
    public static final int DESIRED_TAG_ID = 20;


    public void init(HardwareMap ahwMap) {
        hwMap = ahwMap;

        leftBack = hwMap.get(DcMotor.class, "leftBack");
        leftFront = hwMap.get(DcMotor.class, "leftFront");
        rightFront = hwMap.get(DcMotor.class, "rightFront");
        rightBack = hwMap.get(DcMotor.class, "rightBack");

        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftBack.setDirection(DcMotorSimple.Direction.REVERSE);
        rightFront.setDirection(DcMotorSimple.Direction.FORWARD);
        rightBack.setDirection(DcMotorSimple.Direction.FORWARD);

        launcherRight = hwMap.get(DcMotorEx.class, "launcherRight");//Robot's Right
        launcherRight.setDirection(DcMotorSimple.Direction.FORWARD); // flip to REVERSE if it spins the wrong way
        launcherRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightGate = hwMap.get(Servo.class, "rightGate");
        rightGate.setPosition(.45);

        launcherLeft = hwMap.get(DcMotorEx.class, "launcherLeft");//Robot's Right
        launcherLeft.setDirection(DcMotorSimple.Direction.FORWARD); // flip to REVERSE if it spins the wrong way
        launcherLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftGate = hwMap.get(Servo.class, "leftGate");
        leftGate.setPosition(.45);

        flowerLeft = hwMap.get(Servo.class,"flowerLeft");
        flowerRight = hwMap.get(Servo.class,"flowerRight");
        flowerLeft.setPosition(.70);
        flowerRight.setPosition(.45);
        
        ramp = hwMap.get(CRServo.class, "rampMotor");

        intake = hwMap.get(DcMotor.class, "intakeMotor");
        intake.setDirection(DcMotorSimple.Direction.REVERSE);

        imu = hwMap.get(IMU.class, "imu");
        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.LEFT, RevHubOrientationOnRobot.UsbFacingDirection.UP));
        imu.initialize(parameters);
        imu.resetYaw();

        camera = hwMap.get(Limelight3A.class, "limelight");

        blinkin = hwMap.get(RevBlinkinLedDriver.class, "blinkin");
    }

    //Getters for DriveSubsystem motors
    public DcMotor getLeftFront() {
        return leftFront;
    }
    public DcMotor getRightFront() {
        return rightFront;
    }
    public DcMotor getLeftBack() {
        return leftBack;
    }
    public DcMotor getRightBack() {
        return rightBack;
    }


    public DcMotorEx getLauncherRight() { return launcherRight;}
    public Servo getRightGate() {
        return rightGate;
    }

    public DcMotorEx getLauncherLeft() { return launcherLeft;}
    public Servo getLeftGate() {
        return leftGate;
    }

    public Servo getFlowerLeft(){
        return flowerLeft;
    }
    public Servo getFlowerRight(){
        return flowerRight;
    }

    public CRServo getRamp() {return ramp;}

    public DcMotor getIntake() {return intake;}

    public IMU getImu() {
        return imu;
    }

    //Getters for VisionSubsystem
    public Limelight3A getCamera() {
        return camera;
    }

    public RevBlinkinLedDriver getBlinkin() {
        return blinkin;
    }

/*
    public void startCamera() {
        if (camera != null) {
            camera.pipelineSwitch(0);
            camera.start();
        }
    }

    public void stopCamera() {
        if (camera != null) {
            camera.stop();
        }
    }*/
}




