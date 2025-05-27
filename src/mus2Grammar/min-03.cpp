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
    std::cout << "The scene:\n";
    std::cout << theScene;


    return 0;
}