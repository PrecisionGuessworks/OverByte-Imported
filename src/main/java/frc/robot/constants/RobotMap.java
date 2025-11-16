package frc.robot.constants;

public class RobotMap {
    // Motors
    public static final int DRIVETRAIN_LEFT_FRONT_ID = 01;
    public static final int DRIVETRAIN_LEFT_BACK_ID = 02;
    public static final int DRIVETRAIN_RIGHT_FRONT_ID = 03;
    public static final int DRIVETRAIN_RIGHT_BACK_ID = 04;

    public static final int WINCH_BOTTOM_ID = 05;
    public static final int WINCH_TOP_ID = 06;

    public static final int INTAKE_ID = 20;

    // Pneumatics (Channel Numbers) - Rev Pneumatic Hub
    // NOTE: All channels must be unique (0-15 available)
    public static final int SHOOTER_LATCH_EXTEND = 3,    // Changed from 1 to avoid conflict
        SHOOTER_LATCH_RETRACT = 4,   // Changed from 2 to avoid conflict
        CLAW_EXTEND = 14,
        CLAW_RETRACT = 1,
        FINGER_EXTEND = 2,
        FINGER_RETRACT = 13,
        INTAKE_EXTEND = 0,
        INTAKE_RETRACT = 15;
}
