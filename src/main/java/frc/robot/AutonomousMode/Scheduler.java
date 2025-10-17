/*----------------------------------------------------------------------------*/
/* Copyright (c) 2018 FIRST. All Rights Reserved.                             */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot.AutonomousMode;

import java.util.ArrayList;
import java.util.List;

/**
 * Creates a queue of commands to be executed in a predefined sequence
 */
public class Scheduler {

    private List<Command> commandList = new ArrayList<Command>();

    private int currentCommandIndex;
    private int currentCommandMillis;
    private long startMillis;
    private boolean isStarted;
    private boolean isFinished;
    private boolean runOnceRequested;

    public void AddLoopCommand(int millis, Runnable func) {
        commandList.add(new Command(millis, func, false));
    }

    public void AddRunOnceCommand(Runnable func) {
        commandList.add(new Command(0, func, true));
    }

    public void AddWait(int millis) {
        commandList.add(new Command(millis, () -> {}, false));
    }

    //TODO: Logic created without testing, so it might have some runtime exceptions, worth debugging.
    public void RunIteration() {
        if(isFinished) return;

        if(!isStarted) {
            startMillis = System.nanoTime();
            isStarted = true;
        }

        if(currentCommandIndex + 1 < commandList.size()) {
            currentCommandMillis = commandList.get(currentCommandIndex).Milliseconds;
            runOnceRequested = commandList.get(currentCommandIndex).RunOnce;

            commandList.get(currentCommandIndex).Func.run();

            if(startMillis + (currentCommandMillis * 1000000) < System.nanoTime() || runOnceRequested) {
                currentCommandIndex ++;
                startMillis = System.nanoTime();
            }
        }
        else {
            isFinished = true;
        }
    }

    public void ResetScheduler() {
        isStarted = false;
        isFinished = false;
        currentCommandIndex = 0;
    }
}