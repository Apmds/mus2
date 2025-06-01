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

using namespace std;

void gotoBeacon(double vel )
{

   cout << ".. Rotating until facing beacon 0\n";
   while ( GetBeaconSensor(0).beaconDir < angle::normalize(-10) || GetBeaconSensor(0).beaconDir > angle::normalize(10) ){

       Motors::rotate(0.2,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
   }
   cout << ".. Driving to beacon 0, adjusting heading if necessary\n";
   const double kp= 0.2;
   while ( GetGroundSensor() == 0 == false ){

       Motors::setSpeed(vel);
       Motors::twist(kp * GetBeaconSensor(0).beaconDir,-1);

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
    gotoBeacon(0.1);
    SetVisitingLed(true);
    SetVisitingLed(false);
    Finish();
    MusUtils::wait(1);

    return 0;
}