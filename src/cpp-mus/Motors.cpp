#include "Motors.h"

#include "RobSock.h"

Motors::Motors() : current_left_speed(0), current_right_speed(0) {}

double Motors::angularSpeedFromRad(double angle_rad)
{
    return (angle_rad * 0.5) / 16;
}

void Motors::rotateFromRad(double angle_rad)
{
    double speed = angularSpeedFromRad(angle_rad);
    Motors::rotateFromRadPerSec(speed);
}

void Motors::rotateFromRadPerSec(double angular_speed)
{
    // just twist with 0 linear speed
    this->twist(0.0,angular_speed);

}

void Motors::setLeftSpeed(double speed)
{
    current_left_speed = speed;
}

void Motors::setRightSpeed(double speed)
{
    current_right_speed = speed;
}

void Motors::driveMotors()
{
    DriveMotors(current_left_speed, current_right_speed);
}
void Motors::stop()
{
    current_left_speed = 0;
    current_right_speed = 0;
    DriveMotors(current_left_speed, current_right_speed);
}

void Motors::twist(double linear_speed, double angular_speed){
    double left_speed = linear_speed - angular_speed;
    double right_speed = linear_speed + angular_speed;

    setLeftSpeed(left_speed);
    setRightSpeed(right_speed);
    driveMotors();
}


void Motors::twistLeft(double angular_speed){
    // 0 linear speed so that is no forward/backward movement
    this->twist(0.0, angular_speed);
}


void Motors::twistRight(double angular_speed){
    // 0 linear speed so that is no forward/backward movement
    this->twist(0.0, -angular_speed);
}