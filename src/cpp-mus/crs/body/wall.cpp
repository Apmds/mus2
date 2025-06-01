//
// Created by vcnt on 4/24/25.
//

#include "../head/wall.h"

float wall::getHeight() const{ return this->height;}
std::vector<point> wall::getCorners() const { return this->corners;}

std::string wall::toString() const {
    std::string result = "height: " + std::to_string(this->height) + "\n";
    result += "corners: \n";
    for(const auto& corner : this->corners) {
        result += "\t" + corner.toString() + "\n";
    }
    return result;
}
