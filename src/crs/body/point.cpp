//
// Created by vcnt on 4/24/25.
//

#include "../head/point.h"

std::pair<float, float> point::getPosition() const{
    return this->position;
}

std::string point::toString() const {
    return std::to_string(position.first) + "-" + std::to_string(position.second);
}

point point::operator+(const point& other) const {
    std::pair<float,float> c = {position.first + other.getPosition().first, position.second + other.getPosition().second};
    return point(c);
}

point point::operator-(const point& other) const {
    std::pair<float,float> c = {position.first - other.getPosition().first, position.second - other.getPosition().second};
    return point(c);
}
