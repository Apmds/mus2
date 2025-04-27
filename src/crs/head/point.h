//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_POINT_H
#define CRS_POINT_H

#include <utility>

class point {
private:
    std::pair<float,float> position;
public:
    // constructor
    point() = default;
    point(std::pair<float,float>& p)
        : position(p){}

    point operator+(const point& other) const;
    point operator-(const point& other) const;

    // getters
   [[nodiscard]] std::pair<float,float> getPosition() const;

    // destructor
    virtual ~point() = default;
};


#endif //CRS_POINT_H
