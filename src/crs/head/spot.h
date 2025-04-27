//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_SPOT_H
#define CRS_SPOT_H

#include "point.h"

class spot {
private:
    float facing;
    point p;
public:
    //constructor
    spot(point& p_, float f_)
    : p(p_), facing(f_){}

    // getters
    point getPoint();
    [[nodiscard]] float getFacing();

    // destructor
    virtual ~spot() = default;
};


#endif //CRS_SPOT_H
