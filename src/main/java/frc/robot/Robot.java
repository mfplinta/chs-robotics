/*----------------------------------------------------------------------------*/
/* Copyright (c) 2017-2018 FIRST. All Rights Reserved.                        */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.TimedRobot;
import frc.robot.AutonomousMode.Scheduler;
import frc.robot.Input.DebouncedButton;
import edu.wpi.first.wpilibj.DigitalOutput;
/**
 * The VM is configured to automatically run this class, and to call the
 * functions corresponding to each mode, as described in the TimedRobot
 * documentation. If you change the name of this class or the package after
 * creating this project, you must also update the build.gradle file in the
 * project.
 */
public class Robot extends TimedRobot {

  private MotorController motorController = new MotorController();
  private Scheduler autonomousScheduler = new Scheduler();
  private Joystick gamepad = new Joystick(JoystickMap.GAMEPAD_ID);
  private Joystick flightStick = new Joystick(JoystickMap.FLIGHTSTK_ID);

  /**
   * This function is run when the robot is first started up and should be
   * used for any initialization code.
   */
  @Override
  public void robotInit() {
    /* TODO: Placeholder commands, we need to pick an optimal speed and
     * measure/record the time taken for the robot to complete each movement.
     * Any better way of doing this (e.g. distance) instead of manually timing
     * would be appreciated in the future.
     */
    // Autonomous commands
    
    autonomousScheduler.AddLoopCommand(2500, () -> {
      motorController.driveRobot(0.2, 0.2);
    });
    autonomousScheduler.AddLoopCommand(2500, () -> {
      motorController.setSmallBallFlywheelSpeed(1, true);
    });
    autonomousScheduler.AddRunOnceCommand(() -> {
      motorController.setSmallBallFlywheelSpeed(1, false);
    });
  }

  /**
   * This function is called every robot packet, no matter the mode. Use
   * this for items like diagnostics that you want ran during disabled,
   * autonomous, teleoperated and test.
   *
   * <p>This runs after the mode specific periodic functions, but before
   * LiveWindow and SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {
  }

  /**
   * This autonomous (along with the chooser code above) shows how to select
   * between different autonomous modes using the dashboard. The sendable
   * chooser code works with the Java SmartDashboard. If you prefer the
   * LabVIEW Dashboard, remove all of the chooser code and uncomment the
   * getString line to get the auto name from the text box below the Gyro
   *
   * <p>You can add additional auto modes by adding additional comparisons to
   * the switch structure below with additional strings. If using the
   * SendableChooser make sure to add them to the chooser code above as well.
   */
  @Override
  public void autonomousInit() {
    autonomousScheduler.ResetScheduler();
  }

  /**
   * This function is called periodically during autonomous.
   * ( 15 first seconds )
   */
  @Override
  public void autonomousPeriodic() {
    autonomousScheduler.RunIteration();
  }

  // Vars for teleop mode
  DebouncedButton btnShootBall = new DebouncedButton(flightStick, JoystickMap.FLIGHTSTK_BTN_TRIGGER);
  DebouncedButton btnBigShooter = new DebouncedButton(flightStick, JoystickMap.FLIGHTSTK_BTN_SECONDARY_TRIGGER);
  
  boolean isBigBallSelected = false; // Flight stick controls small ball shooter when false, and big ball shooter when true
  boolean wasEnabled = false;
  /**
   * This function is called periodically during operator control.
   * ( The rest of the match )
   */
  DigitalOutput flashingLight = new DigitalOutput(9);
  
  @Override
  public void teleopPeriodic() {
    

    
    // Control of the ball shooters by the flight stick
    
   
    



    // Tilt for the shooters
    var tiltAxis = flightStick.getRawAxis(JoystickMap.FLIGHTSTK_STICK_YAXIS); // Might be inverted, add *-1 if this is true.
    
  
    motorController.setSmallBallTiltSpeed(tiltAxis);
    

    // Set small ball shooter flywheel speed with slider
    var sliderValue = (flightStick.getRawAxis(JoystickMap.FLIGHTSTK_AXIS_SLIDER) + 1) / 2.0; // Workaround because slider reading goes from -1 to 1
    if(btnShootBall.isButtonPressed()) {
      motorController.setSmallBallFlywheelSpeed(sliderValue, true);
    } else {
      motorController.setSmallBallFlywheelSpeed(sliderValue, false);
    }

    if(btnBigShooter.isButtonPressed()) {
      motorController.setBigBallShootSpeed(sliderValue, true);
    } else {
      motorController.setBigBallShootSpeed(sliderValue, false);
    }
    // Basic gamepad sticks query that is passed to the motors
    // motorController.drive_robot(gamepad.getRawAxis(JoystickMap.GAMEPAD_STICK_LEFT_YAXIS), gamepad.getRawAxis(JoystickMap.GAMEPAD_STICK_RIGHT_YAXIS));

    // GTA 5 Controls (Not tested)
    // R2 : Gas / L2: Brake
    // Left stick: Steering
    var speedMultiplier = 0.5;
    var steerSpeedMultiplier = 0.7 ;
    
    var steerAxis = -(gamepad.getRawAxis(JoystickMap.GAMEPAD_STICK_LEFT_XAXIS)); 
    var primarySpeed = gamepad.getRawAxis(JoystickMap.GAMEPAD_AXIS_R2) - gamepad.getRawAxis(JoystickMap.GAMEPAD_AXIS_L2);
    var leftSideSpeed = speedMultiplier * primarySpeed;
    var rightSideSpeed = speedMultiplier * primarySpeed;
    if(primarySpeed != 0) {
      if(steerAxis > 0) {
        leftSideSpeed += steerAxis * steerSpeedMultiplier;
      }
      else if(steerAxis < 0) {
        rightSideSpeed -= steerAxis * steerSpeedMultiplier;
      }
    } else {
      if(steerAxis > 0) {
        leftSideSpeed = (steerAxis * steerSpeedMultiplier)/2;
        rightSideSpeed = -(steerAxis * steerSpeedMultiplier)/2;
      }
      else if(steerAxis < 0) {
        rightSideSpeed = -(steerAxis * steerSpeedMultiplier)/2;
        leftSideSpeed = (steerAxis * steerSpeedMultiplier)/2;
      }
    }
    
    motorController.driveRobot(leftSideSpeed, rightSideSpeed);
  }

  /**
   * This function is called periodically during test mode.
   */
  @Override
  public void testPeriodic() {
  }
}
