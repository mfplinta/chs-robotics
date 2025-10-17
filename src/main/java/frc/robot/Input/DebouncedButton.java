/*----------------------------------------------------------------------------*/
/* Copyright (c) 2018 FIRST. All Rights Reserved.                             */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot.Input;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.buttons.JoystickButton;

/**
 * Debouncer that fires only once after the joystick button is pressed
 */
public class DebouncedButton {
    private boolean buttonLastState;
    private JoystickButton baseButton;

    public DebouncedButton(Joystick joystick, int buttonId) {
        baseButton = new JoystickButton(joystick, buttonId);
    }

    public boolean isButtonPressed(){
        if(baseButton.get()) {

            return true;
        }

        return false;
    }
    public boolean isButtonFirstPressed() {
        if(baseButton.get() && !buttonLastState) {
            buttonLastState = true;

            return true;
        }

        if(!baseButton.get()) {
            buttonLastState = false;
        }

        return false;
    }
}
