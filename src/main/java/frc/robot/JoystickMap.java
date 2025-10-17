/*----------------------------------------------------------------------------*/
/* Copyright (c) 2018 FIRST. All Rights Reserved.                             */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot;

/** Every controller has its own input layout, here
  * we are mapping these inputs so they can be easily
  * accessed using comprehensible names instead of numbers.
  */
public final class JoystickMap {

    /* Gamepad (Logitech F310) */
    public static final int GAMEPAD_ID = 0; // USB IDs are assigned by the Driver Station

    public static final int GAMEPAD_STICK_LEFT_XAXIS = 0;
    public static final int GAMEPAD_STICK_LEFT_YAXIS = 1;
    public static final int GAMEPAD_STICK_RIGHT_XAXIS = 4;
    public static final int GAMEPAD_STICK_RIGHT_YAXIS = 5;
    public static final int GAMEPAD_BTN_A = 1;
    public static final int GAMEPAD_BTN_X = 3;
    public static final int GAMEPAD_BTN_Y = 4;
    public static final int GAMEPAD_BTN_B = 2;
    public static final int GAMEPAD_BTN_L1 = 5;
    public static final int GAMEPAD_AXIS_L2 = 2;
    public static final int GAMEPAD_BTN_R1 = 6;
    public static final int GAMEPAD_AXIS_R2 = 3;

    /* Flight stick (Logitech Extreme 3D Pro) */
    public static final int FLIGHTSTK_ID = 1;

    public static final int FLIGHTSTK_STICK_XAXIS = 0;
    public static final int FLIGHTSTK_STICK_YAXIS = 1;
    public static final int FLIGHTSTK_AXIS_SLIDER = 3; // Goes from -1 to 1
    public static final int FLIGHTSTK_BTN_TRIGGER = 1;
    public static final int FLIGHTSTK_BTN_SECONDARY_TRIGGER = 2;
}
