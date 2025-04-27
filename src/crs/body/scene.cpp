//
// Created by vcnt on 4/24/25.
//

#include "../head/scene.h"
#include <stdexcept>

// Builder Class Implementation
/*
 * add spot
 */
void scene::builder::setSpot(spot& s) {
    sp = &s;
}

/*
 * add a single target
 */
void scene::builder::addTarget(target& t) {
    targets_.push_back(t);
}

/*
 * add multiple targets
 */
void scene::builder::addTarget(std::vector<target>& t) {
    targets_.insert(targets_.end(), t.begin(), t.end());
}

/*
 * add a single beacon
 */
void scene::builder::addBeacon(beacon& t) {
    beacons_.push_back(t);
}

/*
 * add multiple beacons
 */
void scene::builder::addBeacon(std::vector<beacon>& t) {
    beacons_.insert(beacons_.end(), t.begin(), t.end());
}

/*
 * add a wall
 */
void scene::builder::addWall(wall w) {
    walls_.push_back(w);
}

/*
 * add multiple walls
 */
void scene::builder::addWall(std::vector<wall> w) {
    walls_.insert(walls_.end(), w.begin(), w.end());
}


/*
 * build a valid scene object
 */
scene scene::builder::build() {
    if (sp == nullptr) {
        throw std::runtime_error("Spawn point not set in builder.");
    }
    return scene(*sp, targets_, beacons_,walls_);
}



// Scene class implementation
beacon scene::getBeaconNum(int i) {
    if (i < 0 || i >= bs.size()) {
        throw std::out_of_range("Index out of range");
    }
    return bs[i];
}

std::vector<beacon> scene::getBeacons() {
    return bs;
}

std::vector<target> scene::getTargets() {
    return ts;
}

target scene::getTargetNum(int i) {
    if (i < 0 || i >= ts.size()) {
        throw std::out_of_range("Index out of range");
    }
    return ts[i];
}

spot scene::getSpot() {
    return sp;
}
