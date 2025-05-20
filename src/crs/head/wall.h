//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_WALL_H
#define CRS_WALL_H

#include "point.h"
#include <utility>
#include <vector>
#include <string>

class wall {
private:
    float height;
    std::vector<point> corners;
public:
    wall(std::vector<point> c, float h)
        : corners(std::move(c)), height(h) {}

    [[nodiscard]] float getHeight() const;
    std::vector<point> getCorners();
    [[nodiscard]] std::string toString() const;

    // destructor
    virtual ~wall() = default;

};


#endif //CRS_WALL_H
