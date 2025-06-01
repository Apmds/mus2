//
// Created by vcnt on 4/24/25.
//

#include "../head/pose.h"


std::string pose::toString() const {
    return this->p.toString() + " facing:" + this->heading.toString();
}

point pose::getPosition() const {
    return this->p;
}

angle pose::getheading() const {
    return this->heading;
}
