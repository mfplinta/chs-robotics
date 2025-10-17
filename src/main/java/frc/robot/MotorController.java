/*----------------------------------------------------------------------------*/
/* Copyright (c) 2018 FIRST. All Rights Reserved.                             */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;

import edu.wpi.first.wpilibj.DigitalInput;

/**
 * Control the VictorSPX motors on the CAN bus.
 * 
 * For documentation about how to configure the CAN addresses for the motors visit:
 * https://phoenix-documentation.readthedocs.io/en/latest/ch06_PrepRobot.html
 */
public class MotorController {
    // drivetrain
    // There are 4 motors total for drivetrain, but front and back should be same speed.
    VictorSPX mDriveLeftFront = new VictorSPX(2);
    VictorSPX mDriveLeftBack = new VictorSPX(3);
    VictorSPX mDriveRightFront = new VictorSPX(1);
    VictorSPX mDriveRightBack = new VictorSPX(8);

    // big ball shooter
    VictorSPX mBigBallShoot = new VictorSPX(7);

    // small ball shooter
    VictorSPX mSmallBallFlywheel1 = new VictorSPX(4);
    VictorSPX mSmallBallFlywheel2 = new VictorSPX(6);
    VictorSPX mSmallBallTilt = new VictorSPX(5);

    /* Optional limit switches support.
     * The Digital Inputs are labelled in the RoboRio as "DIO"
     */
    // limit switch big ball tilt
    DigitalInput lsBigBallTilt_up = new DigitalInput(0);
    DigitalInput lsBigBallTilt_down = new DigitalInput(1);

    // limit switch small ball tilt
    DigitalInput lsSmallBallTilt_up = new DigitalInput(2);
    DigitalInput lsSmallBallTilt_down = new DigitalInput(3);

    /**
     * Drive robot - Parameters go from -1 (reverse full speed) to 1 (full speed)
     */
    public void driveRobot(double leftSideSpeed, double rightSideSpeed) {
        mDriveLeftFront.set(ControlMode.PercentOutput, leftSideSpeed);
        mDriveLeftBack.set(ControlMode.PercentOutput, leftSideSpeed);
        mDriveRightFront.set(ControlMode.PercentOutput, rightSideSpeed);
        mDriveRightBack.set(ControlMode.PercentOutput, rightSideSpeed);
    }

    public void setBigBallShootSpeed(double speed, boolean shoot) {
        if(shoot) {
            mBigBallShoot.set(ControlMode.PercentOutput, speed);
        }
        
    }

    public void setSmallBallFlywheelSpeed(double speed, boolean shoot) {
        if(shoot){
            mSmallBallFlywheel1.set(ControlMode.PercentOutput, speed);
            mSmallBallFlywheel2.set(ControlMode.PercentOutput, speed);
        }
        else {
            mSmallBallFlywheel1.set(ControlMode.PercentOutput, 0);
            mSmallBallFlywheel2.set(ControlMode.PercentOutput, 0);
        }
        
    }

    /* The commented lines are for optional limit switch support.
     * Note that if the limit switches are wired to supply positive in the deactivated state,
     * we need to invert the conditions that read the limit switches (e.g !lsBigBallTilt_down.get() to lsBigBallTilt_down.get())
     */
    public void setBigBallTiltSpeed(double speed) {
        //if((speed < 0 && !lsBigBallTilt_down.get()) || (speed > 0 && !lsBigBallTilt_up.get()) || speed == 0) {
          //  mBigBallTilt.set(ControlMode.PercentOutput, speed);
        //}
    }

    public void setSmallBallTiltSpeed(double speed) {
        //if((speed < 0 && !lsSmallBallTilt_down.get()) || (speed > 0 && !lsSmallBallTilt_up.get()) || speed == 0) {
            mSmallBallTilt.set(ControlMode.PercentOutput, speed);
        //}
    }
}
