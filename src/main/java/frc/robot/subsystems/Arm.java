package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

public class Arm
{
    private TalonFX _armMotor;

    public Arm()
    {
        _armMotor = new TalonFX(1);
    }

    public void setArmSpeed(double speed)
    {
        _armMotor.set(speed);
    }
}
