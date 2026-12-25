package org.firstinspires.ftc.teamcode.robotSystems;


import com.qualcomm.robotcore.hardware.DcMotorEx;

public class ShooterSubsystem {
    RobotHardware hardware;

    public ShooterSubsystem(RobotHardware hardware) {
        this.hardware = hardware;
    }


    public void setVelocity(double velocity, DcMotorEx launcher) {
        // Converting the RPM velocity to ticks per second
        velocity = (velocity * 28.0) / 60;
        launcher.setVelocity(velocity);// Go to RobotHardware REVERSE if it spins the wrong way

    }

    public boolean isUpToSpeed(double target, DcMotorEx launcher) {
        double threshold = 25; //Allows for the motor to be up to 50 rpm lower than needed
        target = ((target - threshold) * 28) / 60;
        boolean NectarMotor = launcher.getVelocity() > target;
        return NectarMotor;
    }

    public void powerShooter(double val) {
        hardware.getLauncherRight().setPower(val); // Go to RobotHardware REVERSE if it spins the wrong way

    }

    public void powerOff() {
        hardware.getLauncherRight().setPower(0);

    }



    public void openAndCloseRightGate(int counter) {
         if(counter > 10){
            hardware.getRightGate().setPosition(0.45);

        }else{
             hardware.getRightGate().setPosition(1);
         }

    }

    public void flowerUp() {
        hardware.getFlowerLeft().setPosition(.7);
        hardware.getFlowerRight().setPosition(.45);
    }

    public void flowerDown() {
        hardware.getFlowerLeft().setPosition(.17);
        hardware.getFlowerRight().setPosition(.93);
    }

    public void setLeft(double pos) {
        hardware.getFlowerLeft().setPosition(pos);
    }
    public void setRight(double pos) {
    hardware.getFlowerRight().setPosition(pos);
}
}










