// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.Commands.DeployIntakeSequence;
import frc.robot.Commands.RetractIntakeSequence;
import frc.robot.Commands.ShootSequence;
import frc.robot.Subsystems.Claw.ClawSubsystem;
import frc.robot.Subsystems.Drivetrain.DrivetrainSubsystem;
import frc.robot.Subsystems.Drivetrain.states.OpenLoopState;
import frc.robot.Subsystems.Intake.IntakeSubsystem;
import frc.robot.Subsystems.Punch.PunchSubsystem;
import frc.robot.constants.Constants;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // Controllers
  private final XboxController driver = Constants.joysticks.DRIVER;
  private final XboxController operator = Constants.joysticks.OPERATOR;

  // Subsystems
  private final DrivetrainSubsystem drivetrain = new DrivetrainSubsystem();
  private final ClawSubsystem claw = new ClawSubsystem();
  private final IntakeSubsystem intake = new IntakeSubsystem();
  private final PunchSubsystem punch = new PunchSubsystem();

  public RobotContainer() {
    configureDefaultCommands();
    configureBindings();
  }

  /**
   * Set default commands for subsystems
   */
  private void configureDefaultCommands() {
    // Set drivetrain default command to driver control
    drivetrain.setDefaultCommand(new OpenLoopState(drivetrain));

    // Set intake motor to be controlled by operator triggers
    intake.setDefaultCommand(
      new RunCommand(
        () -> intake.setPower(operator.getRightTriggerAxis() - operator.getLeftTriggerAxis()),
        intake
      )
    );
  }

  /**
   * Configure button bindings for teleop control
   *
   * DRIVER (Controller 0):
   *   - Left Stick: Forward/Backward
   *   - Right Stick: Turning
   *   - Left Bumper: "Yeet" mode (boost)
   *   - Right Bumper: Half speed mode
   *
   * OPERATOR (Controller 1):
   *   - A Button: Open finger
   *   - B Button: Close finger
   *   - X Button: Raise claw
   *   - Y Button: Lower claw
   *   - Left Bumper: Deploy intake sequence
   *   - Right Bumper: Retract intake sequence
   *   - Start Button: Shoot sequence
   *   - Left Trigger: Intake reverse
   *   - Right Trigger: Intake forward
   */
  private void configureBindings() {
    // OPERATOR CONTROLS

    // Claw controls (simple instant commands)
    new JoystickButton(operator, XboxController.Button.kA.value)
        .onTrue(new InstantCommand(() -> claw.openFinger(), claw));

    new JoystickButton(operator, XboxController.Button.kB.value)
        .onTrue(new InstantCommand(() -> claw.closeFinger(), claw));

    new JoystickButton(operator, XboxController.Button.kX.value)
        .onTrue(new InstantCommand(() -> claw.raiseClaw(), claw));

    new JoystickButton(operator, XboxController.Button.kY.value)
        .onTrue(new InstantCommand(() -> claw.lowerClaw(), claw));

    // Intake sequences (complex sequential commands)
    new JoystickButton(operator, XboxController.Button.kLeftBumper.value)
        .onTrue(new DeployIntakeSequence(claw, intake));

    new JoystickButton(operator, XboxController.Button.kRightBumper.value)
        .onTrue(new RetractIntakeSequence(claw, intake));

    // Shoot sequence
    new JoystickButton(operator, XboxController.Button.kStart.value)
        .onTrue(new ShootSequence(claw, punch));
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}

