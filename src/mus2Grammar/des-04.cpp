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

     std::string fname= MusUtils::read("Insert scene file path");
     scene theScene= SceneLoader::load(fname);
     double start= theScene.spots;
    for ( auto& t : theScene.targets ) {
        std::cout << "Target "+t.id+" is "+t.position<->start + " units of length away\n";
    }


    return 0;
}