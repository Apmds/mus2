//
// Created by vcnt on 4/24/25.
//

#include "../head/scene.h"
#include <stdexcept>
#include <iostream>

// Builder Class Implementation
/*
 * add spot
 */
void scene::builder::addSpot(pose &s) {
    spots_.push_back(s);
}

/*
 * add a single target
 */
void scene::builder::addTarget(target& t) {
    targets_.push_back(t);
}

/*
 * add a single beacon
 */
void scene::builder::addBeacon(beacon& t) {
    beacons_.push_back(t);
}

/*
 * add a wall
 */
void scene::builder::addWall(wall w) {
    walls_.push_back(w);
}

/*
 * build a valid scene object
 */
scene scene::builder::build() {

    return {spots_, targets_, beacons_,walls_};
}

// Scene class implementation
beacon scene::getBeacon(const int i) const {
    if (i < 0 || i >= bs.size()) {
        throw std::out_of_range("Index out of range");
    }
    return bs[i];
}

std::vector<beacon> scene::getBeacons() const {
    return bs;
}

std::vector<target> scene::getTargets() const {
    return ts;
}

target scene::getTarget(const int i) const {
    if (i < 0 || i >= ts.size()) {
        throw std::out_of_range("Index out of range");
    }
    return ts[i];
}

std::vector<pose> scene::getSpots() const {
    return ss;
}

pose scene::getSpot(const int i) const {
    if (i < 0 || i >= ss.size()) {
        throw std::out_of_range("Index out of range");
    }
    return ss[i];
}

std::string scene::toString() const {

    std::string result = "Scene:\n";

    result += "spots:\n";
    for (auto& s : this->ss) {
        result += s.toString() + "\n";
    }
    result += "\ntargets:\n";
    for (auto& t : this->ts) {
        result += t.toString() + "\n";
    }
    result += "\nbeacons:\n";
    for (auto& b : this->bs) {
        result += b.toString() + "\n";
    }
    result += "\nwalls:\n";
    for (auto& w : this->ws) {
        result += w.toString() + "\n";
    }


    return result;
}


