/*
 * C++ CiberRato agent doing the same as min-01.mus
 */

#include "RobSock.h"

#include <stdio.h>
#include <stdint.h>
#include <stdlib.h>
#include <unistd.h>
#include <math.h>
#include "Motors.h"

void readSensors()
{
    do { ReadSensors(); } while (GetStartButton() == false);
}

void wait(unsigned int n)
{
    while (n > 0) { readSensors(); n--; }
}



int main(int argc, char *argv[])
{
    Motors motors;
    /* connect to simulator */
    const char * name = "teste";
    const char * host = "127.0.0.1";
    if (InitRobot(name, 0, host) == -1)
    {
       fprintf(stderr, "Robot \"%s\" fail connecting to simulator @address \"%s\"\n", name, host);
       exit(1);
    }
    wait(1);

    // test motors
    
    printf("Twisting to the left\n");
    motors.twistLeft(0.5);
    wait(10);
    
    printf("Twisting to the right\n");
    motors.twist(0.0, -0.5);
    wait(10);
    
    printf("Rotating with ang speed");
    motors.rotateFromRad(0.5);
    wait(10);
    
    printf("twist");
    motors.twist(0.5, 0.5);
    wait(10);
    
    printf("stop");
    motors.stop();
    
}
