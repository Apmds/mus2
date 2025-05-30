//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_TARGET_H
#define CRS_TARGET_H

# include "point.h"

class target {
private:
    float radius;
    point p;
public:
    //constructor
    target(point p_, float r_)
        : p(p_), radius(r_){}

    // getters
    point getPosition();
    [[nodiscard]] float getRadius();
    [[nodiscard]] std::string toString() const;

    // destructor
    virtual ~target() = default;
};
inline std::ostream& operator<<(std::ostream& os, const target& b) {
    return os << b.toString();
}

#endif //CRS_TARGET_H
