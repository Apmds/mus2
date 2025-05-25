#ifndef MOTORS_H
#define MOTORS_H

#include "../crs/head/angle.h"

class Motors
{
private:
    static double current_left_speed;
    static double current_right_speed;

    /*
    Converts an angle in radians to the corresponding speed
    :param angle_rad: angle in radians
    */
    static double angularSpeedFromRad(double angle_rad);

public:
    /*
    Sets the speed of the motors to 0
    */
    static void stop();

    /*
    Sets the speed of the motors
    */
    static void setLeftSpeed(double speed);
    static void setRightSpeed(double speed);

    /*
    Drives the motors with the current speeds
    */
    static void driveMotors();
    static void driveMotors(double Lspeed, double Rspeed);

    /*
    Calculates the speed of the motors and rotates the robot
    :param angle_rad: angle in radians
    */
    static void rotate(angle a, unsigned int side);

    /*
    Rotates the robot at a given angular speed
    Positive values for clockwise rotation
    :param angular_speed: angular speed in radians per second
    */
    static void rotate(double angular_speed, unsigned int side);

    /*
    Rotates the robot while moving forward/backward
    :param linear_speed: linear speed is the speed of the robot in the forward/backward direction
    :param angular_speed: angular speed is the speed of the robot in the rotation direction
    */
    static void twist(double linear_speed, double angular_speed);

    /*
    Rotates the robot to the left
    :param angular_speed: angular speed in radians per second
    */
    static void twistLeft(double angular_speed);

    /*
    Rotates the robot to the right
    :param angular_speed: angular speed in radians per second
    */
    static void twistRight(double angular_speed);
};


#endif
