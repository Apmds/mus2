#include <string>
#include "SceneLoader.h"
#include <iostream>


int main(){
    
    scene s= SceneLoader::load("../../examples/min-01.crs");
    
    std::cout << s.toString() << std::endl;
    
    return 0;
}