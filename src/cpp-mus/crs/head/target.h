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
    int id;
public:
    //constructors
    target() : radius(0.0f), p(), id(0) {}
    target(point p_, float r_, int _i)
        : p(p_), radius(r_), id(_i){}

    // getters
    int getId() const;
    point getPosition() const;
    float getX() const;
    float getY() const;
    [[nodiscard]] float getRadius() const;
    [[nodiscard]] std::string toString() const;

    // destructor
    virtual ~target() = default;
};
inline std::ostream& operator<<(std::ostream& os, const target& b) {
    return os << b.toString();
}

#endif //CRS_TARGET_H
