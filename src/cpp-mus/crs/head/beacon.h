//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_BEACON_H
#define CRS_BEACON_H

#include "point.h"
#include <iostream>

class beacon{
private:
    float height;
    point p;

public:
    // constructor
    beacon(const point p_, float h)
        : height(h), p(p_){}

    // getters
    float getHeight();
    point getPosition();
    [[nodiscard]] std::string toString() const;
    // destructor
    virtual ~beacon() = default;

    
};

inline std::ostream& operator<<(std::ostream& os, const beacon& b) {
    return os << b.toString();
}
#endif //CRS_BEACON_H
