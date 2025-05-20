#ifndef SCENELOADER_H
#define SCENELOADER_H

#include "../crs/head/scene.h"
#include <string>

class SceneLoader
{
public:
    static scene load(std::string file_name);
};


#endif