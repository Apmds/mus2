//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_TARGET_H
#define CRS_TARGET_H

# include "point.h"
#include <string>

class target {
private:
    float radius;
    point p;
public:
    //constructor
    target(point& p_, float r_)
        : p(p_), radius(r_){}

    // getters
    point getPoint();
    [[nodiscard]] float getRadius();
    [[nodiscard]] std::string toString() const;

    // destructor
    virtual ~target() = default;
};


#endif //CRS_TARGET_H
