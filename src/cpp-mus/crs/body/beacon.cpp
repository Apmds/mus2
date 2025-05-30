//
// Created by vcnt on 4/24/25.
//

#include "../head/beacon.h"

float beacon::getHeight() {
    return this->height;
}
point beacon::getPosition(){ return this->p; }

std::string beacon::toString() const {
    return this->p.toString() + " height: " + std::to_string(this->height);
}
