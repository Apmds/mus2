//
// Created by vcnt on 5/6/25.
//

#include "../head/angle.h"
#include <stdexcept>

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

float angle::getValue() const {
    return this->val;
}

std::string angle::toString() const {
    return std::to_string(this->val);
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



