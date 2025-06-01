//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_POSE_H
#define CRS_POSE_H

#include "point.h"
#include "angle.h"

class pose {
private:
    angle heading;
    point p;
public:
    //constructors
    pose() : p(), heading() {}
    pose(point p_, angle f_)
    : p(p_), heading(f_){}
    pose(point p_, float f_)
    : p(p_), heading(angle(f_)){}

    // getters
    float getX() const;
    float getY() const;
    angle getH() const;
    [[nodiscard]] point getPosition()const ;
    [[nodiscard]] angle getheading()const;

    [[nodiscard]] std::string toString() const;

    // destructor
    virtual ~pose() = default;
};
inline std::ostream& operator<<(std::ostream& os, const pose& b) {
    return os << b.toString();
}

#endif //CRS_pose_H
