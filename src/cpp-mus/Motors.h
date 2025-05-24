#ifndef MOTORS_H
#define MOTORS_H

#include "../crs/head/angle.h"

class Motors
{
private:
    double current_left_speed;
    double current_right_speed;
    
    /*
    Converts an angle in radians to the corresponding speed
    :param angle_rad: angle in radians
    */
    static double angularSpeedFromRad(double angle_rad);
    
public:

    Motors();
    
    /*
    Sets the speed of the motors to 0
    */
    void stop();
    
    /*
    Sets the speed of the motors
    */
    void setLeftSpeed(double speed);
    void setRightSpeed(double speed);
    
    /*
    Drives the motors with the current speeds
    */
    void driveMotors();
    void driveMotors(double Lspeed, double Rspeed);
    
    /*
    Calculates the speed of the motors and rotates the robot
    :param angle_rad: angle in radians
    */
    void rotateFromRad(double angle_rad, unsigned int side);
    void rotateFromRad(double angle_rad);
    void rotateFromRad(angle a);
    void rotateFromRad(angle a, unsigned int side);
    
    /*
    Rotates the robot at a given angular speed
    Positive values for clockwise rotation
    :param angular_speed: angular speed in radians per second
    */
    void rotateFromRadPerSec(double angular_speed, unsigned int side);
    void rotateFromRadPerSec(double angular_speed);
    void rotateFromRadPerSec(angle a);
    void rotateFromRadPerSec(angle a, unsigned int side);
    
    /*
    Rotates the robot while moving forward/backward
    :param linear_speed: linear speed is the speed of the robot in the forward/backward direction
    :param angular_speed: angular speed is the speed of the robot in the rotation direction
    */
    void twist(double linear_speed, double angular_speed);
    
    /*
    Rotates the robot to the left
    :param angular_speed: angular speed in radians per second
    */
    void twistLeft(double angular_speed);
    
    /*
    Rotates the robot to the right
    :param angular_speed: angular speed in radians per second
    */
    void twistRight(double angular_speed);
};


#endif