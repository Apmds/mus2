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

void gotoBeacon(int bn , double vel  =  0.1)
{

    point dst;
   cout << dst.distance(point(make_pair(GetX(),GetY())));
   const pose r= pose(point(make_pair(0,0)),0);
    vector<vector<double>> path;
}

int main(int argc, char *argv[])
{

    /* connect to simulator */
    const char * name = "little_mouse2025-05-29T23:22:39.621741942Z";
    const char * host = "127.0.0.1";
    if (InitRobot(name, 0, host) == -1)
    {
       fprintf(stderr, "Robot \"%s\" fail connecting to simulator @address \"%s\"\n", name, host);
       exit(1);
    }
    MusUtils::wait(1);
    gotoBeacon(12);
    SetVisitingLed(true);
    SetVisitingLed(false);
    Finish();
    MusUtils::wait(1);

    return 0;
}
