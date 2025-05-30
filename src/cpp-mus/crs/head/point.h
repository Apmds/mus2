//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_POINT_H
#define CRS_POINT_H

#include "string"
#include <utility>
#include "angle.h"

class point {
private:
    std::pair<float,float> position = {0.0f, 0.0f};
public:
    // constructor
    point() = default;
    point(std::pair<float,float> p)
        : position(p){}

    point operator+(const point& other) const;
    point operator-(const point& other) const;
    
    float x() const;
    float y() const;
    
    angle atan2() const;

    float distance(const point& other);

    // getters
    [[nodiscard]] std::pair<float,float> getPosition() const;
    [[nodiscard]] std::string toString() const;

    // destructor
    virtual ~point() = default;
};

inline std::ostream& operator<<(std::ostream& os, const point& b) {
    return os << b.toString();
}
#endif //CRS_POINT_H
