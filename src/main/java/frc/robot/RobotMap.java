package frc.robot;

import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.math.util.Units;

/**
 * define Hardware Ports in here
 */
@SuppressWarnings("unused")
public class RobotMap {

    /*
     * Below are the motor ports and CAN Id's for all the motors on the robot.  
     */
    
    //Drivetrain Motors
    public static int FrontLeftDrive = 1;
    public static int FrontLeftSteer = 2;
    public static int FrontRightDrive = 3;
    public static int FrontRightSteer = 4;
    public static int BackLeftDrive = 5;
    public static int BacklLeftSteer = 6;
    public static int BackRightDrive = 7;
    public static int BackRightSteer = 8;

    //Drivetrain CanIDs
    public static int FrontLeftCanDrive = 2;
    public static int FrontLeftCanSteer = 1;
    public static int FrontRightCanDrive = 4;
    public static int FrontRightCanSteer = 3;
    public static int BackLeftCanDrive = 6;
    public static int BackLeftCanSteer = 5;
    public static int BackRightCanDrive = 8;
    public static int BackRightCanSteer = 7;

    //Shooter & Indexer Motors
    public static int ShooterFlyWheel = 10;
    public static int Indexer = 9;

    //Shooter & Indexer CanIDs
    public static int ShooterFlywheelCan = 28;
    public static int IndexerCan = 10;

    /*
     * Constants - ie. Joystick deadbands, dimentions, ratios
     */

    //Max Speeds / Move Speeds

    public static double ShootMaxSpeed = 1; //Is between 0 & 1
    public static double MovementMaxSpeed = 1; // Is between 0 & 1
    public static double IndexerMaxSpeed = 1;  // Is between 0 & 1
    public static final double ROBOT_MASS = (148 - 20.3) * 0.453592; // 32lbs * kg per pound
    public static final Matter CHASSIS    = new Matter();
    public static final double LOOP_TIME  = 0.13; //s, 20ms + 110ms sprk max velocity lag
    public static final double MAX_SPEED  = Units.feetToMeters(14.5);
  // Maximum speed of the robot in meters per second, used to limit acceleration.

//  public static final class AutonConstants
//  {
//
//    public static final PIDConstants TRANSLATION_PID = new PIDConstants(0.7, 0, 0);
//    public static final PIDConstants ANGLE_PID       = new PIDConstants(0.4, 0, 0.01);
//  }

  public class DrivebaseConstants
  {

    // Hold time on motor brakes when disabled
    public static final double WHEEL_LOCK_TIME = 10; // seconds
  }

  public class OperatorConstants
  {

    // Joystick Deadband
    public static final double DEADBAND        = 0.1;
    public static final double LEFT_Y_DEADBAND = 0.1;
    public static final double RIGHT_X_DEADBAND = 0.1;
    public static final double TURN_CONSTANT    = 6;
  }
}