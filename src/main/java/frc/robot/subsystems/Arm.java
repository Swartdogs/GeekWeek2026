package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Arm extends SubsystemBase
{
    public enum ArmPosition
    {
        Down(0), Forward(90), Up(180);

        public final double angle;

        private ArmPosition(double armAngle)
        {
            angle = armAngle;
        }
    }

    private TalonFX          _armMotor;
    private DutyCycleEncoder _encoder;
    private PIDController    _pid;
    private ArmPosition      _desiredPosition;

    public Arm()
    {
        _armMotor = new TalonFX(1);
        _encoder  = new DutyCycleEncoder(0, 360, 0);
        _pid      = new PIDController(0.01, 0, 0);

        _desiredPosition = ArmPosition.Down;
    }

    public void setArmPosition(ArmPosition position)
    {
        _desiredPosition = position;
    }

    public boolean armAtPosition()
    {
        return Math.abs(_encoder.get() - _desiredPosition.angle) < 5;
    }

    @Override
    public void periodic()
    {
        double currentAngle = _encoder.get();
        double desiredAngle = _desiredPosition.angle;

        double speed = _pid.calculate(currentAngle, desiredAngle);

        _armMotor.set(speed);
    }
}
