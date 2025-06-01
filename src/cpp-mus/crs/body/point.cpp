//
// Created by vcnt on 4/24/25.
//

#include "../head/point.h"
#include <cmath>

std::pair<float, float> point::getPosition() const{
    return this->position;
}

std::string point::toString() const {
    return std::to_string(position.first) + "," + std::to_string(position.second);
}


float point::getX() const{
    return position.first;
};
float point::getY() const{
    return position.second;
};

point point::operator+(const point& other) const {
    std::pair<float,float> c = {position.first + other.getPosition().first, position.second + other.getPosition().second};
    return point(c);
}

point point::operator-(const point& other) const {
    std::pair<float,float> c = {position.first - other.getPosition().first, position.second - other.getPosition().second};
    return point(c);
}

float point::distance(const point& other) {
    std::pair<float, float> otherpos = other.getPosition();
    return std::sqrt(std::pow(otherpos.first - position.first, 2) + std::pow(otherpos.second - position.second, 2));
}
angle point::atan2() const {
    return angle(std::atan2(position.second, position.first));
}
