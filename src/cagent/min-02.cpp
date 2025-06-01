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

void gotoTarget(float angularSpeed , int rotationTime , float linearSpeed , int aheadTime )
{

   cout << ".. Rotating until facing beacon 0\n";

   Motors::rotate(angularSpeed,1);

   Motors::driveMotors();
   MusUtils::wait(1);
   MusUtils::wait(rotationTime - 1);
   cout << ".. Driving toward target, hopefully\n";

   Motors::setSpeed(linearSpeed);

   Motors::driveMotors();
   MusUtils::wait(1);
   MusUtils::wait(aheadTime - 1);
   Motors::stop();
   MusUtils::wait(1);

}

int main(int argc, char *argv[])
{

     int n= stoi(MusUtils::read("Insert number of units to move forward: "));
    /* connect to simulator */
    const char * name = "Topo Gigio";
    const char * host = "127.0.0.1";
    if (InitRobot(name, 0, host) == -1)
    {
       fprintf(stderr, "Robot \"%s\" fail connecting to simulator @address \"%s\"\n", name, host);
       exit(1);
    }
    MusUtils::wait(1);
     angle alpha;
    alpha = angle(GetBeaconSensor(0).beaconDir);

    gotoTarget(alpha / 16.0, 16, 0.1, n);
    Finish();
    MusUtils::wait(1);

    return 0;
}