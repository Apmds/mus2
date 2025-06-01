//
// Created by vcnt on 4/24/25.
//

#include "../head/target.h"

point target::getPosition(){
    return this->p;
}
float target::getRadius(){
    return this->radius;
}
int target::getId() const {
    return this->id;
}

std::string target::toString() const {
    return this->p.toString() + " radius: " + std::to_string(this->radius);
}
