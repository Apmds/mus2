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


int main(int argc, char *argv[])
{

     string fname= MusUtils::read("Insert scene file path");
     scene theScene= SceneLoader::load(fname);
    cout << "The scene:\n";
    cout << theScene;

    return 0;
}