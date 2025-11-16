# OverByte Robot Testing Checklist - 2025 Revival

## Pre-Power-On Checks

### Hardware Verification
- [ ] RoboRIO is properly mounted and secured
- [ ] Rev Pneumatic Hub is properly wired and powered
- [ ] All pneumatic solenoid channels match RobotMap.java assignments:
  - [ ] Shooter Latch: Channels 3 (extend) & 4 (retract)
  - [ ] Claw: Channels 14 (extend) & 1 (retract)
  - [ ] Finger: Channels 2 (extend) & 13 (retract)
  - [ ] Intake: Channels 0 (extend) & 15 (retract)
- [ ] PWM motor controllers connected:
  - [ ] Left Front Drive: PWM 1
  - [ ] Left Back Drive: PWM 2
  - [ ] Right Front Drive: PWM 3
  - [ ] Right Back Drive: PWM 4
- [ ] CAN motor controllers connected and ID'd:
  - [ ] Winch Top: CAN ID 6
  - [ ] Winch Bottom: CAN ID 5
  - [ ] Intake Motor: CAN ID 20
- [ ] Air compressor connected and functional
- [ ] Battery fully charged (12.6V+)
- [ ] All pneumatic lines are secure and leak-free

### Software Verification
- [ ] Code successfully builds (`./gradlew build`)
- [ ] Code deploys to RoboRIO without errors (`./gradlew deploy`)
- [ ] Driver Station connects to robot
- [ ] Two Xbox controllers connected (Driver: Port 0, Operator: Port 1)

---

## First Power-On Tests (DO NOT MOVE ROBOT YET)

### Phase 1: Pneumatics Testing (Robot Disabled)
**IMPORTANT: Keep robot disabled for these tests**

1. **Enable Robot in Disabled Mode**
   - [ ] Pneumatic Hub shows up in Driver Station
   - [ ] No error messages in Driver Station console
   - [ ] Compressor runs and builds pressure (120 PSI)

2. **Initial Subsystem States**
   - [ ] Claw should be raised (ARM_UP) on startup
   - [ ] Finger should be closed (FINGER_DOWN) on startup
   - [ ] Intake should be stowed (retracted) on startup
   - [ ] Punch should be retracted on startup

### Phase 2: Enable Robot - Static Tests

3. **Enable Teleop Mode**
   - [ ] Robot enables without errors
   - [ ] No brownouts or voltage drops
   - [ ] Driver Station shows "Teleop Enabled"

4. **Test Individual Claw Actions (Operator Controller)**
   - [ ] **A Button**: Finger opens
   - [ ] **B Button**: Finger closes
   - [ ] **X Button**: Claw/arm raises
   - [ ] **Y Button**: Claw/arm lowers
   - [ ] Verify no mechanical collisions during movement

5. **Test Intake Pneumatics (Operator Controller)**
   - [ ] **Left Trigger**: Intake motor spins in reverse
   - [ ] **Right Trigger**: Intake motor spins forward
   - [ ] Triggers control intake motor speed proportionally
   - [ ] Motor stops when triggers released

---

## Phase 3: Drivetrain Testing

### CRITICAL: Motor Direction Check
**Before driving, verify motor directions with robot on blocks or disabled**

6. **Verify Motor Inversions**
   - [ ] Place robot on blocks (wheels off ground) OR
   - [ ] Have team members ready to stop robot immediately
   - [ ] Push driver left stick forward (small amount)
   - [ ] **EXPECTED**: All wheels spin forward
   - [ ] **IF WRONG**: Adjust inversions in DrivetrainSubsystem.java:26-27
     - Try: Left side inverted, right side normal
     - Or: Right side inverted (current), left side normal
     - Or: Both sides inverted

7. **Drive Test (Low Speed)**
   - [ ] Driver right bumper: Half-speed mode works
   - [ ] Left stick forward: Robot moves forward
   - [ ] Left stick backward: Robot moves backward
   - [ ] Right stick left: Robot turns left
   - [ ] Right stick right: Robot turns right
   - [ ] All movements are smooth (slew rate limiter working)

8. **Drive Test (Full Speed)**
   - [ ] Release right bumper: Full speed enabled
   - [ ] Driver left bumper: "Yeet mode" (boost) bypasses slew rate
   - [ ] Verify robot responds quickly in yeet mode
   - [ ] Verify robot is controllable at full speed

---

## Phase 4: Sequential Command Testing

### IMPORTANT: Watch for mechanical collisions during sequences

9. **Deploy Intake Sequence (Operator Left Bumper)**
   - [ ] Step 1: Claw/arm lowers
   - [ ] Delay: ~0.3 seconds
   - [ ] Step 2: Finger opens
   - [ ] Delay: ~0.2 seconds
   - [ ] Step 3: Intake deploys
   - [ ] **CHECK**: No collisions between claw, finger, and intake
   - [ ] **ADJUST**: If collisions occur, increase delays in DeployIntakeSequence.java

10. **Retract Intake Sequence (Operator Right Bumper)**
    - [ ] Step 1: Finger closes
    - [ ] Delay: ~0.3 seconds
    - [ ] Step 2: Claw/arm raises
    - [ ] Delay: ~0.4 seconds
    - [ ] Step 3: Intake retracts
    - [ ] **CHECK**: No collisions during retraction
    - [ ] **ADJUST**: If collisions occur, increase delays in RetractIntakeSequence.java

11. **Shoot Sequence (Operator Start Button)**
    - [ ] Step 1: Finger raises/opens
    - [ ] Delay: ~0.3 seconds
    - [ ] Step 2: Punch fires (extends)
    - [ ] Delay: ~0.5 seconds (punch stays extended)
    - [ ] Step 3: Punch retracts to stowed position
    - [ ] **CHECK**: Sequence completes smoothly
    - [ ] **ADJUST**: Tune delays in ShootSequence.java if needed

---

## Phase 5: Full System Integration

12. **Competition Simulation**
    - [ ] Practice full intake cycle:
      - Deploy intake → Spin intake in → Retract intake
    - [ ] Practice shooting sequence multiple times
    - [ ] Drive while operating mechanisms
    - [ ] Verify no electrical brownouts during high load
    - [ ] Test emergency stop (disable robot) - all mechanisms stop

13. **Dual-Operator Test**
    - [ ] Driver focuses on driving
    - [ ] Operator controls all mechanisms
    - [ ] Verify no controller conflicts
    - [ ] Practice coordinated movements

---

## Common Issues & Fixes

### Issue: Robot spins in place instead of driving forward
**Fix**: Motor inversions are wrong. Adjust DrivetrainSubsystem.java:26-27
- Try inverting the opposite side from what's currently inverted

### Issue: Pneumatic solenoid doesn't move
**Fix**: Check pneumatic channel assignments in RobotMap.java match physical wiring

### Issue: Mechanisms collide during sequences
**Fix**: Increase wait delays in sequence command files:
- DeployIntakeSequence.java (lines 14-15)
- RetractIntakeSequence.java (lines 16-17)
- ShootSequence.java (lines 15-16)

### Issue: Intake motor doesn't respond
**Fix**: Verify CAN ID 20 matches the physical motor controller CAN ID

### Issue: Compressor won't build pressure
**Fix**:
- Check air compressor power connection
- Verify pneumatic hub is receiving 12V power
- Check for air leaks in pneumatic lines

### Issue: Driver Station shows "No Robot Communication"
**Fix**:
- Verify RoboRIO has power (green LED on)
- Check Ethernet connection to radio
- Verify team number is 1646 in Driver Station
- Try rebooting RoboRIO

---

## Tuning Parameters

### Sequence Timing (adjust these if collisions occur)
Located in `src/main/java/frc/robot/Commands/`

**DeployIntakeSequence.java:**
```java
private static final double ARM_LOWER_DELAY = 0.3;  // Line 14
private static final double FINGER_OPEN_DELAY = 0.2; // Line 15
```

**RetractIntakeSequence.java:**
```java
private static final double FINGER_CLOSE_DELAY = 0.3; // Line 16
private static final double ARM_RAISE_DELAY = 0.4;    // Line 17
```

**ShootSequence.java:**
```java
private static final double FINGER_RAISE_DELAY = 0.3; // Line 15
private static final double PUNCH_FIRE_DELAY = 0.5;   // Line 16
```

### Drive Tuning
Located in `src/main/java/frc/robot/constants/Constants.java`

```java
public static final double POSITIVE_SLEW_RATE_LIMIT = 0.95;  // Acceleration limit
public static final double NEGATIVE_SLEW_RATE_LIMIT = -1.75; // Deceleration limit
public static final double THROTTLE_SCALER = 0.8;             // Max speed %
public static final double ROTATION_SCALAR = 0.2;             // Turn sensitivity
```

---

## Controller Layout Reference

### Driver (Xbox Controller 0)
- **Left Stick Y-Axis**: Forward/Backward throttle
- **Right Stick X-Axis**: Left/Right turning
- **Left Bumper**: "Yeet Mode" (boost - bypasses slew rate)
- **Right Bumper**: Half-speed mode

### Operator (Xbox Controller 1)
- **A Button**: Open finger
- **B Button**: Close finger
- **X Button**: Raise claw/arm
- **Y Button**: Lower claw/arm
- **Left Bumper**: Deploy intake sequence
- **Right Bumper**: Retract intake sequence
- **Start Button**: Shoot sequence
- **Left Trigger**: Intake motor reverse (variable speed)
- **Right Trigger**: Intake motor forward (variable speed)

---

## Post-Testing Notes

### What Went Well:
_Record successful tests here_

### Issues Encountered:
_Record any problems and how they were fixed_

### Timing Adjustments Made:
_Record any delay changes made to sequence commands_

### Motor Inversion Changes:
_Record final motor inversion settings_

### Next Steps:
_What needs to be tested or improved next_

---

**Good luck bringing OverByte back to life! 🤖⚡**
