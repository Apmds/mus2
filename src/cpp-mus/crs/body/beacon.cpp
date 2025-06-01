//
// Created by vcnt on 4/24/25.
//

#include "../head/beacon.h"

float beacon::getHeight() const{
    return this->height;
}
point beacon::getPosition() const { return this->p; }
int beacon::getId() const {
    return this->id;
}

float beacon::getX() const {
    return this->p.getX();
}
float beacon::getY() const {
    return this->p.getY();
}

std::string beacon::toString() const {
    return this->p.toString() + " height: " + std::to_string(this->height);
}
