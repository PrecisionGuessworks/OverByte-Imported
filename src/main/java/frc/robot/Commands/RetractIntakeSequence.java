package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.Subsystems.Claw.ClawSubsystem;
import frc.robot.Subsystems.Intake.IntakeSubsystem;

/**
 * Sequential command to retract intake mechanism safely
 * Sequence: Close finger → Wait → Raise arm → Wait → Retract intake
 * This prevents mechanisms from crashing into each other
 */
public class RetractIntakeSequence extends SequentialCommandGroup {

    // Tunable delays (in seconds) - adjust during testing
    private static final double FINGER_CLOSE_DELAY = 0.3;
    private static final double ARM_RAISE_DELAY = 0.4;

    public RetractIntakeSequence(ClawSubsystem claw, IntakeSubsystem intake) {
        addCommands(
            // Step 1: Close the finger
            new InstantCommand(() -> claw.closeFinger(), claw),

            // Step 2: Wait for finger to close
            new WaitCommand(FINGER_CLOSE_DELAY),

            // Step 3: Raise the arm
            new InstantCommand(() -> claw.raiseClaw(), claw),

            // Step 4: Wait for arm to clear
            new WaitCommand(ARM_RAISE_DELAY),

            // Step 5: Retract the intake
            new InstantCommand(() -> intake.retractIntake(), intake)
        );
    }
}
