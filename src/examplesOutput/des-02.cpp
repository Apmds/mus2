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

void gotoBeacon(int bn , double vel )
{

   cout << "Going to beacon" << bn << "at speed" << vel << "\n";
   cout << ".. Rotating until facing beacon\n";
    angle delta= GetBeaconSensor(bn).beaconDir;
   while ( delta < angle::normalize(-10) || delta > angle::normalize(10) ){

       Motors::rotate(0.2,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
       delta = GetBeaconSensor(bn).beaconDir;

   }
   cout << "\n..Driving to beacon, adjusting direction if necessary\n";
   const double kp= 0.2;
   while ( GetGroundSensor() != bn ){

       Motors::setSpeed(vel);
       Motors::twist(kp * delta,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
       delta = GetBeaconSensor(bn).beaconDir;

   }
   Motors::stop();
   MusUtils::wait(1);
}
void gotoPosition(point dst , double vel , double margin )
{

   cout << "Going to point" << dst << "at speed" << vel << "with margin" << margin;
   cout << ".. Rotating to roughly face destination point\n";
    point cur= point(make_pair(GetX(),GetY()));
    angle delta= (dst - cur).atan2() - GetCompassSensor();
   while ( delta < angle::normalize(-10) || delta > angle::normalize(10) ){

       Motors::rotate(0.2,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
       cur = point(make_pair(GetX(),GetY()));

       delta = (dst - cur).atan2() - GetCompassSensor();

   }
   cout << ".. Approach destination point until given margin is reached\n";
   const double kp= 0.2;
    double distance= cur.distance(dst);
   while ( distance > margin ){

       Motors::setSpeed(vel);
       Motors::twist(kp * delta,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
       cur = point(make_pair(GetX(),GetY()));

       distance = cur.distance(dst);

       delta = (dst - cur).atan2() - GetCompassSensor();

   }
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
     point start= point(make_pair(GetX(),GetY()));
    cout << "Visiting target areas\n";
     int n= GetNumberOfBeacons();
     int i= 1;
    while ( i <= n ){
        cout << "Going to beacon" << i << "\n";
        gotoBeacon(i, 0.1);
        SetVisitingLed(true);
        SetVisitingLed(false);
    }
    cout << "returning to the starting spot\n";
    SetReturningLed(true);
    SetReturningLed(false);
    gotoPosition(start, 0.1, 2);
    gotoPosition(start, 0.02, 0.2);
    Finish();
    MusUtils::wait(1);

    return 0;
}