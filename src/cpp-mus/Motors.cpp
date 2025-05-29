#include "Motors.h"
#include <cmath>
#include "RobSock.h"

// Initialize static members
double Motors::current_left_speed = 0.0;
double Motors::current_right_speed = 0.0;
double Motors::linear_speed = 0.0;

double Motors::angularSpeedFromRad(double angle_rad) {
    // Convert angle in radians to appropriate angular speed
    // The exact implementation may depend on robot-specific parameters
    return angle_rad;
}

void Motors::stop() {
    current_left_speed = 0.0;
    current_right_speed = 0.0;
    linear_speed = 0.0;
}

void Motors::setLeftSpeed(double speed) {
    current_left_speed = speed;
}

void Motors::setRightSpeed(double speed) {
    current_right_speed = speed;
}

void Motors::setSpeed(double speed) {
    linear_speed = speed;
    current_left_speed = speed;
    current_right_speed = speed;
}

void Motors::driveMotors() {
    DriveMotors(current_left_speed, current_right_speed);
}

void Motors::driveMotors(double Lspeed, double Rspeed) {
    setLeftSpeed(Lspeed);
    setRightSpeed(Rspeed);
    driveMotors();
}

void Motors::rotate(angle a, int side) {
    // Calculate the angular speed from the angle
    double angular_speed = angularSpeedFromRad(angle::deg2rad(a.getValue()));
    rotate(angular_speed, side);
}

void Motors::rotate(double angular_speed, int side) {
    // Rotate the robot based on the angular speed and side
    // side: -1 for left, 1 for right
    if (side == -1) {
        // Left rotation: left wheel backward, right wheel forward
        setLeftSpeed(-angular_speed);
        setRightSpeed(angular_speed);
    } else if (side == 1) {
        // Right rotation: left wheel forward, right wheel backward
        setLeftSpeed(angular_speed);
        setRightSpeed(-angular_speed);
    } else {
        // No rotation
        stop();
    }
    driveMotors();
}

void Motors::twist(double angular_speed, int side) {
    // Move forward/backward while rotating
    // side: -1 for left, 1 for right, 0 for no rotation
    if (side == -1) {
        // Left twist: reduce left wheel speed
        setLeftSpeed(linear_speed - angular_speed);
        setRightSpeed(linear_speed + angular_speed);
    } else if (side == 1) {
        // Right twist: reduce right wheel speed
        setLeftSpeed(linear_speed + angular_speed);
        setRightSpeed(linear_speed - angular_speed);
    } else {
        // No rotation, just move forward/backward
        setLeftSpeed(linear_speed);
        setRightSpeed(linear_speed);
    }
    driveMotors();
}