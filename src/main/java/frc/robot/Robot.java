// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc.robot.subsystems.Arm;
import frc.robot.subsystems.Arm.ArmPosition;

/**
 * The methods in this class are called automatically corresponding to each
 * mode, as described in the TimedRobot documentation. If you change the name of
 * this class or the package after creating this project, you must also update
 * the Main.java file in the project.
 */
public class Robot extends TimedRobot
{
    private XboxController _controller;
    private Arm            _arm;
    private Autos          _autos;

    /**
     * This function is run when the robot is first started up and should be used
     * for any initialization code.
     */
    public Robot()
    {
        _controller = new XboxController(0);
        _arm        = new Arm();
        _autos      = new Autos(_arm);
    }

    @Override
    public void robotPeriodic()
    {
        CommandScheduler.getInstance().run();
    }

    @Override
    public void autonomousInit()
    {
        CommandScheduler.getInstance().schedule(_autos.wave());
    }

    @Override
    public void autonomousPeriodic()
    {
    }

    @Override
    public void teleopInit()
    {
    }

    @Override
    public void teleopPeriodic()
    {
        if (_controller.getAButtonPressed())
        {
            _arm.setArmPosition(ArmPosition.Down);
        }
        else if (_controller.getBButtonPressed())
        {
            _arm.setArmPosition(ArmPosition.Forward);
        }
        else if (_controller.getYButtonPressed())
        {
            _arm.setArmPosition(ArmPosition.Up);
        }
    }

    @Override
    public void disabledInit()
    {
    }

    @Override
    public void disabledPeriodic()
    {
    }
}
