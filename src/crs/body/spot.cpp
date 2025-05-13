//
// Created by vcnt on 4/24/25.
//

#include "../head/spot.h"

// getters
point spot::getPoint(){ return this->p;}
angle spot::getFacing(){ return this->facing;}

std::string spot::toString() const {
    return this->p.toString() + " facing:" + this->facing.toString();
}

