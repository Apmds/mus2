#include "Mus2.h"
#include "RobSock.h"
#include "../src/crs/head/all.h"

class Mus2 {
    void readSensors()
    {
        do { ReadSensors(); } while (GetStartButton() == false);
    }

    void wait(unsigned int n)
    {
        while (n > 0) { readSensors(); n--; }
    }

    void rotate(double speed,unsigned int side){
        // DriveMotors(double lPow,double rPow);
        if (side ==RIGHT){
            DriveMotors(-speed, speed);
        }else if (side ==LEFT){
            DriveMotors(speed, -speed);
        }
    }

    void speed(double speed){
        DriveMotors(speed,speed);
    }
    
    void stop(){
        DriveMotors(0,0);
    }
};
