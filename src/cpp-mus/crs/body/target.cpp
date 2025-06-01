//
// Created by vcnt on 4/24/25.
//

#include "../head/target.h"

point target::getPosition() const{
    return this->p;
}
float target::getRadius() const{
    return this->radius;
}
int target::getId() const {
    return this->id;
}

float target::getX() const {
    return this->p.getX();
}
float target::getY() const {
    return this->p.getY();
}

std::string target::toString() const {
    return this->p.toString() + " radius: " + std::to_string(this->radius);
}
