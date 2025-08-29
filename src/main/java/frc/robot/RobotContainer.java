// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandJoystick;
import frc.robot.subsystems.arm;

public class RobotContainer {

  private arm armSubsystem = new arm(0);

  private final CommandJoystick joystick = new CommandJoystick(0);

  public RobotContainer() {
    configureBindings();
  }

//configure bindings here
  private void configureBindings() {

  //povUp bindings
    joystick.povUp().onTrue(armSubsystem.moveArm(-0.2));
    joystick.povUp().onFalse(armSubsystem.moveArm(0));

  //povDown bindings
    joystick.povDown().onTrue(armSubsystem.moveArm(0.2));
    joystick.povDown().onFalse(armSubsystem.moveArm(0));

    joystick.button(7)
    .onTrue(armSubsystem.moveArm(0.4))
    .onFalse(armSubsystem.moveArm(0));

    joystick.button(2)
    .onTrue(armSubsystem.moveArm(0.2))
    .onFalse(armSubsystem.moveArm(0));

    joystick.button(1)
    .onTrue(armSubsystem.moveArm(1))
    .onFalse(armSubsystem.moveArm(0));


  }


  public void loop(){
    SmartDashboard.putNumber("Joystick X", joystick.getX());
    SmartDashboard.putNumber("Joystick Y", joystick.getY());
    SmartDashboard.putBoolean("PovUP", joystick.povUp().getAsBoolean());
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
