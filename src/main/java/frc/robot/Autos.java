package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.Arm;
import frc.robot.subsystems.Arm.ArmPosition;

public class Autos
{
    private Arm _arm;

    public Autos(Arm arm)
    {
        _arm = arm;
    }

    public Command wave()
    {
        return Commands.sequence(
                // Start down
                Commands.run(() -> _arm.setArmPosition(ArmPosition.Down)), Commands.waitUntil(() -> _arm.armAtPosition()),

                // Wave up
                Commands.run(() -> _arm.setArmPosition(ArmPosition.Up)), Commands.waitUntil(() -> _arm.armAtPosition()),

                // And back down again
                Commands.run(() -> _arm.setArmPosition(ArmPosition.Down)), Commands.waitUntil(() -> _arm.armAtPosition())
        );
    }
}
