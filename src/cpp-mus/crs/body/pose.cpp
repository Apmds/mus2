//
// Created by vcnt on 4/24/25.
//

#include "../head/pose.h"

// getters
point pose::getPoint(){ return this->p;}
angle pose::getFacing(){ return this->facing;}

std::string pose::toString() const {
    return this->p.toString() + " facing:" + this->facing.toString();
}

