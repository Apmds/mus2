//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_BEACON_H
#define CRS_BEACON_H

#include "point.h"


class beacon{
private:
    float height;
    point p;

public:
    // constructor
    beacon(point& p_, float h)
        : p(p_), height(h){}

    // getters
    float getHeight();
    point getPoint();

    // destructor
    virtual ~beacon() = default;

};


#endif //CRS_BEACON_H
