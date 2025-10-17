/*----------------------------------------------------------------------------*/
/* Copyright (c) 2018 FIRST. All Rights Reserved.                             */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot.AutonomousMode;

/**
 * Add your docs here.
 */
public class Command {
    public int Milliseconds;
    public Runnable Func;
    public boolean RunOnce;

    public Command(int milliseconds, Runnable func, boolean runOnce) {
        Milliseconds = milliseconds;
        Func = func;
        RunOnce = runOnce;
    }
}

