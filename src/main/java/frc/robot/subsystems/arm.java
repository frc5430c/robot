package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class arm extends SubsystemBase {


    double cache = 0;
    private TalonSRX armMotor;

    public arm(int id){
          armMotor = new TalonSRX(id);
    }

    public void setSpeed(double speed) {
        cache = speed;
        armMotor.set(ControlMode.PercentOutput, speed);
    }

    public Command moveArm(double speed){
        return Commands.runOnce(() -> setSpeed(speed), this);
    }

    @Override
    public void periodic(){
        SmartDashboard.putNumber("Speed", cache);
    }
    
}
