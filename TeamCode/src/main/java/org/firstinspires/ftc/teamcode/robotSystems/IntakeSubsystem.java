package org.firstinspires.ftc.teamcode.robotSystems;


public class IntakeSubsystem {
    RobotHardware hardware;

    public IntakeSubsystem(RobotHardware hardware) { this.hardware = hardware;}
public void powerOnIntake(){hardware.getIntake().setPower(1);}
    public void powerOffIntake(){hardware.getIntake().setPower(0);}
    public void powerOnRamp(){hardware.getRamp().setPower(.65);}
    public void powerOffRamp(){hardware.getRamp().setPower(0);}
}



