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

void gotoBeacon(int bn, double vel)
{

   std::cout << "Going to beacon" << bn << "at speed" << vel << "\n";
   std::cout << ".. Rotating until facing beacon\n";
    angle delta= GetBeaconSensor(bn).beaconDir;
   while ( delta < angle::normalize(-10) || delta > angle::normalize(10) ){

       Motors::rotate(0.2,-1);
       MusUtils::wait(1);

       Motors::driveMotors();
       MusUtils::wait(1);
       delta = GetBeaconSensor(bn).beaconDir;

   }
   std::cout << "\n..Driving to beacon, adjusting direction if necessary\n";
   const double kp= 0.2;
   while (  != bn ){

       Motors::setSpeed(vel);
       Motors::twist(kp * delta,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
       delta = GetBeaconSensor(bn).beaconDir;

   }
   Motors::stop();
   MusUtils::wait(1);
}
void gotoPosition(point dst, double vel, double margin)
{

   std::cout << "Going to point" << dst << "at speed" << vel << "with margin" << margin;
   std::cout << ".. Rotating to roughly face destination point\n";
    point cur= {GetX(),GetY()};
    angle delta= atan((dst - cur));
   while ( delta < angle::normalize(-10) || delta > angle::normalize(10) ){

       Motors::rotate(0.2,-1);
       MusUtils::wait(1);

       Motors::driveMotors();
       MusUtils::wait(1);
       cur = {GetX(),GetY()};

       delta = atan((dst - cur));

   }
   std::cout << ".. Approach destination point until given margin is reached\n";
   const double kp= 0.2;
    double distance= cur.distance(dst);
   while ( distance > margin ){

       Motors::setSpeed(vel);
       Motors::twist(kp * delta,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
       distance = cur.distance(dst);

   }
}

int main(int argc, char *argv[])
{

    /* connect to simulator */
    const char * name = "Topo Gigio";
    const char * host = ;
    if (InitRobot(name, 0, host) == -1)
    {
       fprintf(stderr, "Robot \"%s\" fail connecting to simulator @address \"%s\"\n", name, host);
       exit(1);
    }
    MusUtils::wait(1);
     point start= {GetX(),GetY()};
    std::cout << "Visiting target areas\n";
     int n= GetNumberOfBeacons();
     int i= 1;
    while ( i <= n ){
        std::cout << "Going to beacon" << i << "\n";
        gotoBeacon();
        SetVisitingLed(true);
        SetVisitingLed(true);
    }
    std::cout << "returning to the starting spot\n";
    SetReturningLed(true);
    SetReturningLed(true);
    gotoPosition();
    gotoPosition();
    Finish();
    MusUtils::wait(1);


    return 0;
}