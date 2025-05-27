#include "RobSock.h"
#include "Motors.h"
#include "SceneLoader.h"
#include "musUtils.h"

#include <stdio.h>
#include <stdint.h>
#include <stdlib.h>
#include <unistd.h>
#include <cmath>
#include <vector>
#include <iostream>
#include <string>

void gotoBeacon(double vel)
{

   std::cout << ".. Rotating until facing beacon 0\n";
   while ( GetBeaconSensor(0).beaconDir < angle::normalize(-10) || GetBeaconSensor(0).beaconDir > angle::normalize(10) ){

       Motors::rotate(0.2,-1);
       MusUtils::wait(1);

       Motors::driveMotors();
       MusUtils::wait(1);
   }
   std::cout << ".. Driving to beacon 0, adjusting heading if necessary\n";
   const double kp= 0.2;
   while (  == false ){

       Motors::setSpeed(vel);
       Motors::twist(kp * beacon0sense,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
   }
   Motors::stop();
   MusUtils::wait(1);
}

int main(int argc, char *argv[])
{

    /* connect to simulator */
    const char * name = "Topo Gigio";
    const char * host = "127.0.0.1";
    if (InitRobot(name, 0, host) == -1)
    {
       fprintf(stderr, "Robot \"%s\" fail connecting to simulator @address \"%s\"\n", name, host);
       exit(1);
    }
    MusUtils::wait(1);
    gotoBeacon();
    SetVisitingLed(true);
    SetVisitingLed(true);
    Finish();
    MusUtils::wait(1);


    return 0;
}