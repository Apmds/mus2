//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_WALL_H
#define CRS_WALL_H

#include "point.h"
#include <utility>
#include <vector>

class wall {
private:
    float height;
    std::vector<point> corners;
public:
    wall() : height(0.0f), corners() {}
    wall(std::vector<point> c, float h)
        : corners(std::move(c)), height(h) {}

    [[nodiscard]] float getHeight() const;
    std::vector<point> getCorners() const;
    [[nodiscard]] std::string toString() const;

    // destructor
    virtual ~wall() = default;

};
inline std::ostream& operator<<(std::ostream& os, const wall& b) {
    return os << b.toString();
}

#endif //CRS_WALL_H
