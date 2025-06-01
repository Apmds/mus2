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
    int id;

public:
    // constructors
    beacon() : height(0.0f), p(), id(0) {}
    beacon(const point p_, float h, int id_)
        : height(h), p(p_) , id(id_){}

    // getters
    int getId() const;
    float getHeight() const;
    point getPosition() const;
    float getX() const;
    float getY() const;
    [[nodiscard]] std::string toString() const;
    // destructor
    virtual ~beacon() = default;


};

inline std::ostream& operator<<(std::ostream& os, const beacon& b) {
    return os << b.toString();
}
#endif //CRS_BEACON_H
