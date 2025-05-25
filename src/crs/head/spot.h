//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_SPOT_H
#define CRS_SPOT_H

#include "point.h"
#include "angle.h"

class spot {
private:
    angle facing;
    point p;
public:
    //constructor
    spot(point& p_, angle f_)
    : p(p_), facing(f_){}

    // getters
    [[nodiscard]] point getPoint();
    [[nodiscard]] angle getFacing();

    [[nodiscard]] std::string toString() const;

    // destructor
    virtual ~spot() = default;
};
inline std::ostream& operator<<(std::ostream& os, const spot& b) {
    return os << b.toString();
}

#endif //CRS_SPOT_H
