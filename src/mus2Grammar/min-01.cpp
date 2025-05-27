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
     angle alpha;
    alpha = GetCompassSensor();

    std::cout << "Rotating to face North\n";

    Motors::rotate(alpha / 16.0,1);
    MusUtils::wait(1);

    Motors::driveMotors();
    MusUtils::wait(1);
    MusUtils::wait(15);
    std::cout << "Going ahead during " << 100 << " cycles\n";

    Motors::setSpeed(0.1);

    Motors::driveMotors();
    MusUtils::wait(1);
    MusUtils::wait(10*10 - 1);
    Motors::stop();
    MusUtils::wait(1);
    Finish();
    MusUtils::wait(1);


    return 0;
}