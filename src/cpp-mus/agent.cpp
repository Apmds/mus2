/*
 * Generated agent from mus2
 */

#include "Mus2.h"
#include "RobSock.h"
#include "Motors.h"
#include "SceneLoader.h"
#include "musUtils.h"

#include <stdio.h>
#include <stdint.h>
#include <stdlib.h>
#include <unistd.h>
#include <math.h>
#include <iostream>
#include <string>




int main(int argc, char *argv[])
{
    Motors motors;

    std::string fname = MusUtils::read("Insert scene file path");

    scene theScene = SceneLoader::load(fname);

    std::cout << "The scene:\n";
    // print the scene
    std::cout << theScene.toString();

    /* signal end of run */
    Finish();
    MusUtils::wait(1);
}
