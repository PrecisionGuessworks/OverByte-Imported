package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.Subsystems.Claw.ClawSubsystem;
import frc.robot.Subsystems.Punch.PunchSubsystem;

/**
 * Sequential command to shoot/fire the punch mechanism
 * Sequence: Raise finger → Wait → Release punch → Wait → Retract punch
 */
public class ShootSequence extends SequentialCommandGroup {

    // Tunable delays (in seconds) - adjust during testing
    private static final double FINGER_RAISE_DELAY = 0.3;
    private static final double PUNCH_FIRE_DELAY = 0.5;  // How long punch stays extended

    public ShootSequence(ClawSubsystem claw, PunchSubsystem punch) {
        addCommands(
            // Step 1: Raise the finger to clear the projectile
            new InstantCommand(() -> claw.openFinger(), claw),

            // Step 2: Wait for finger to clear
            new WaitCommand(FINGER_RAISE_DELAY),

            // Step 3: Fire the punch
            new InstantCommand(() -> punch.shootPunchPiston(), punch),

            // Step 4: Wait for punch to fire
            new WaitCommand(PUNCH_FIRE_DELAY),

            // Step 5: Retract punch back to stowed position
            new InstantCommand(() -> punch.retractPunchPiston(), punch)
        );
    }
}
