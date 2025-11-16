package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.Subsystems.Claw.ClawSubsystem;
import frc.robot.Subsystems.Intake.IntakeSubsystem;

/**
 * Sequential command to deploy intake mechanism safely
 * Sequence: Lower arm → Wait → Open finger → Deploy intake
 */
public class DeployIntakeSequence extends SequentialCommandGroup {

    // Tunable delays (in seconds) - adjust during testing
    private static final double ARM_LOWER_DELAY = 0.3;
    private static final double FINGER_OPEN_DELAY = 0.2;

    public DeployIntakeSequence(ClawSubsystem claw, IntakeSubsystem intake) {
        addCommands(
            // Step 1: Lower the arm
            new InstantCommand(() -> claw.lowerClaw(), claw),

            // Step 2: Wait for arm to clear
            new WaitCommand(ARM_LOWER_DELAY),

            // Step 3: Open the finger
            new InstantCommand(() -> claw.openFinger(), claw),

            // Step 4: Wait for finger to open
            new WaitCommand(FINGER_OPEN_DELAY),

            // Step 5: Deploy the intake
            new InstantCommand(() -> intake.deployIntake(), intake)
        );
    }
}
