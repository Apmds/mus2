//
// Created by vcnt on 5/6/25.
//

#include "../head/angle.h"
#include <stdexcept>
#include <cmath>

angle angle::operator+(const angle &other) const {
    const float v = this->val + other.val;
    return angle(normalize(v));
}

angle angle::operator-(const angle &other) const {
    const float v = this->val - other.val;
    return angle(normalize(v));
}

angle angle::operator*(const angle &other) const {
    const float v = this->val * other.val;
    return angle(normalize(v));
}

angle angle::operator/(const angle &other) const {
    if (other.val == 0) {
        throw std::runtime_error("Invalid angle operation: division by 0");
    }
    const float v = this->val / other.val;
    return angle(normalize(v));
}

angle angle::operator-(const float &other) const {
    return angle(normalize(this->val -other));
}

angle angle::operator+(const float &other) const {

    return angle(normalize(this->val + other));
}

angle angle::operator*(const float &other) const {

    return angle(normalize(this->val * other));
}

angle angle::operator/(const float &other) const {

    if (other == 0) {
        throw std::runtime_error("Invalid angle operation: division by 0");
    }

    return angle(normalize(this->val / other));
}

angle angle::operator-(const int &other) const {
    return angle(normalize(this->val - static_cast<float>(other) ) );
}

angle angle::operator+(const int &other) const {
    return angle(normalize(this->val + static_cast<float>(other) ) );
}

angle angle::operator*(const int &other) const {
    return angle(normalize(this->val * static_cast<float>(other) ) );
}

angle angle::operator/(const int &other) const {
    if (other == 0) {
        throw std::runtime_error("Invalid angle operation: division by 0");
    }
    return angle(normalize(this->val / static_cast<float>(other) ) );
}

float angle::getDegrees() const {
    return this->val;
}

float angle::getRadians() const {
    return deg2rad(this->val);
}

float angle::deg2rad(float degress) {
    return static_cast<float>( degress * M_PI / 180 );
}

float angle::rad2deg(float radians) {
    return static_cast<float>( radians * 180 / M_PI );
}

std::string angle::toString() const {
    return "degrees:" + std::to_string(this->val);
}

float angle::normalize(const float angle) {
    if (angle > -180 && angle <= 180) {
        return angle;
    }
    float fixedAngle = angle;

    while (fixedAngle <= -180) {
        fixedAngle += 360;
    }
    while (fixedAngle > 180) {
        fixedAngle -= 360;
    }
    return fixedAngle;
}



