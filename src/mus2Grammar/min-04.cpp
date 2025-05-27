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

void b1(double spd, int v1)
{

   b1();
   spd = (double)spd;

   MusUtils::wait(50);
   std::cout << spd;
}
void b2()
{

}

int main(int argc, char *argv[])
{

    /* connect to simulator */
    const char * name = "Pessoa";
    const char * host = "127.0.0.1";
    if (InitRobot(name, 0, host) == -1)
    {
       fprintf(stderr, "Robot \"%s\" fail connecting to simulator @address \"%s\"\n", name, host);
       exit(1);
    }
    MusUtils::wait(1);
     int z= 5 + (int)5.5;
     std::string hhhhhhhh= MusUtils::read("h: ");
     std::string str= "bruh" + hhhhhhhh;
    Finish();
    MusUtils::wait(1);


    return 0;
}