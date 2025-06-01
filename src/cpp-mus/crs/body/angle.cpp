//
// Created by vcnt on 5/6/25.
//

#include "../head/angle.h"
#include <stdexcept>

angle angle::operator+(const angle &other) const {
    const float v = this->val + other.val;
    return angle(normalize(v));
}

bool angle::operator==(const angle &other) const {
    return this->val == other.val;
}
bool angle::operator!=(const angle &other) const {
    return this->val != other.val;
}
bool angle::operator<(const angle &other) const {
    return this->val < other.val;
}
bool angle::operator>(const angle &other) const {
    return this->val > other.val;
}
bool angle::operator<=(const angle &other) const {
    return this->val <= other.val;
}
bool angle::operator>=(const angle &other) const {
    return this->val >= other.val;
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

angle angle::operator+(const float other) const {
    const float v = this->val + other;
    return angle(normalize(v));
}

angle angle::operator-(const float other) const {
    const float v = this->val - other;
    return angle(normalize(v));
}

angle angle::operator*(const float other) const {
    const float v = this->val * other;
    return angle(normalize(v));
}

angle angle::operator/(const float other) const {
    if (other == 0) {
        throw std::runtime_error("Invalid angle operation: division by 0");
    }
    const float v = this->val / other;
    return angle(normalize(v));
}
angle& angle::operator=(float other) {
    val = other;
    return *this;
}
