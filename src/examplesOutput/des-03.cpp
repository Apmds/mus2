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

void avoidObstacles(double vel , double margin )
{

   auto frontal = [](){
   return 0;
   };
   auto onLeft = [](){
   return 1;
   };
   auto onRight = [](){
   return 2;
   };
    double fdist= 1.0 / // TODO: infraredCall;
    double ldist= 1.0 / // TODO: infraredCall;
    double rdist= 1.0 / // TODO: infraredCall;
   const double kp= 10;
   while ( fdist < margin || ldist < margin || rdist < margin ){
       if (GetBumperSensor() || fdist < margin){
           if (ldist < rdist){

               Motors::rotate(vel,1);

               Motors::driveMotors();
               MusUtils::wait(1);
           }
           else {

              Motors::rotate(vel,-1);

              Motors::driveMotors();
              MusUtils::wait(1);
           }
       }
       else if (ldist < margin){

          Motors::setSpeed(vel);
          Motors::twist(kp * (2 * margin - ldist),1);

          Motors::driveMotors();
          MusUtils::wait(1);
       }
       else {

          Motors::setSpeed(vel);
          Motors::twist(kp * (2 * margin - rdist),-1);

          Motors::driveMotors();
          MusUtils::wait(1);
       }
       fdist = 1.0 / // TODO: infraredCall;

       ldist = 1.0 / // TODO: infraredCall;

       rdist = 1.0 / // TODO: infraredCall;

   }
}
void gotoBeacon(int bn , double vel )
{

   cout << "Going to beacon" << bn << "at speed" << vel << "\n";
   cout << ".. Rotating until facing beacon\n";
   auto delta = [](){
   return GetBeaconSensor(bn).beaconDir;
   };
   while ( delta() < angle::normalize(-10) || delta() > angle::normalize(10) ){

       Motors::rotate(0.1,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
   }
   cout << "\n..Driving to beacon adjusting direction if necessary\n";
   const double kp= 0.2;
   while ( GetGroundSensor() != bn ){
       avoidObstacles(vel, 0.5);

       Motors::setSpeed(vel);
       Motors::twist(kp * delta,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
   }
   Motors::stop();
   MusUtils::wait(1);
}
void gotoPosition(point dst , double vel , double margin )
{

   cout << "Going to point" << dst << "at speed" << vel << "with margin" << margin;
   cout << ".. Rotating to roughly face destination point\n";
   auto cur = [](){
   return point(make_pair(GetX(),GetY()));
   };
   auto delta = [](){
   return (dst - cur()).atan2() - GetCompassSensor();
   };
   while ( delta() < angle::normalize(-10) || delta() > angle::normalize(10) ){

       Motors::rotate(0.2,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
   }
   cout << ".. Approach destination point until given margin is reached\n";
   const double kp= 0.2;
   auto distance = [](){
   return cur.distance(dst);
   };
   while ( distance() > margin ){
       avoidObstacles(vel, 0.5);

       Motors::setSpeed(vel);
       Motors::twist(kp * delta,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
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
        i = i + 1;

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