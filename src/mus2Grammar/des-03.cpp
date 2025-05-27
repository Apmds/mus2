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

void avoidObstacles(double vel, double margin)
{

    double fdist= 1.0 / infraredfrontalsense;
    double ldist= 1.0 / infraredonLeftsense;
    double rdist= 1.0 / infraredonRightsense;
   const double kp= 0.05;
   while ( fdist < margin || ldist < margin || rdist < margin ){
       if (GetBumperSensor() || fdist < margin){
           if (ldist < rdist){

               Motors::rotate(vel,1);
               MusUtils::wait(1);

               Motors::driveMotors();
               MusUtils::wait(1);
           }
           else {

              Motors::rotate(vel,-1);
              MusUtils::wait(1);

              Motors::driveMotors();
              MusUtils::wait(1);
           }
       }
       else if (ldist < margim){

          Motors::setSpeed(vel);
          Motors::twist(kp * ldist,1);

          Motors::driveMotors();
          MusUtils::wait(1);
       }
       else {

          Motors::setSpeed(vel);
          Motors::twist(kp * rdist,-1);

          Motors::driveMotors();
          MusUtils::wait(1);
       }
       fdist = 1.0 / infraredfrontalsense;

       ldist = 1.0 / infraredonLeftsense;

       rdist = 1.0 / infraredonRightsense;

   }
}
void gotoBeacon(int bn, double vel)
{

   std::cout << "Going to beacon" << bn << "at speed" << vel << "\n";
   std::cout << ".. Rotating until facing beacon\n";

   while ( delta < angle::normalize(-10) || delta > angle::normalize(10) ){

       Motors::rotate(0.1,-1);
       MusUtils::wait(1);

       Motors::driveMotors();
       MusUtils::wait(1);
   }
   std::cout << "\n..Driving to beacon adjusting direction if necessary\n";
   const double kp= 0.2;
   while (  != bn ){
       avoidObstacles();

       Motors::setSpeed(vel);
       Motors::twist(kp * delta,-1);

       Motors::driveMotors();
       MusUtils::wait(1);
   }
   Motors::stop();
   MusUtils::wait(1);
}
void gotoPosition(point dst, double vel, double margin)
{

   std::cout << "Going to point" << dst << "at speed" << vel << "with margin" << margin;
   std::cout << ".. Rotating to roughly face destination point\n";


   while ( delta < angle::normalize(-10) || delta > angle::normalize(10) ){

       Motors::rotate(0.2,-1);
       MusUtils::wait(1);

       Motors::driveMotors();
       MusUtils::wait(1);
   }
   std::cout << ".. Approach destination point until given margin is reached\n";
   const double kp= 0.2;

   while ( distance > margin ){
       avoidObstacles();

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