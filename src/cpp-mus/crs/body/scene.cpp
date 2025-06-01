//
// Created by vcnt on 4/24/25.
//

#include "../head/scene.h"
#include <stdexcept>
#include <iostream>
#include <fstream>
#include <filesystem>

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

wall scene::getWall(const int i) const {
    if (i < 0 || i >= ws.size()) {
        throw std::out_of_range("Index out of range");
    }
    return ws[i];
}

std::vector<wall> scene::getWalls() const {
    return ws;
}

/*
 * build a valid scene object
 */
scene scene::builder::build() {
    return {spots_, targets_, beacons_, walls_};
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



void scene::export2(scene::ftypes ft, std::string sceneName) const {
    if (ft == scene::ftypes::XML) {
        std::string xmlOutput = "<scene Name=\"" + sceneName + ">\n";

        // Export beacons
        for (const auto& b : bs) {
            xmlOutput += "\t<Beacon X=\"" + std::to_string(b.getPosition().getX()) +
                         "\" Y=\"" + std::to_string(b.getPosition().getY()) +
                         "\" Height=\"" + std::to_string(b.getHeight()) + "\"/>\n";
        }

        // Export targets
        for (const auto& t : ts) {
            xmlOutput += "\t<Target X=\"" + std::to_string(t.getPosition().getX()) +
                         "\" Y=\"" + std::to_string(t.getPosition().getY()) +
                         "\" Radius=\"" + std::to_string(t.getRadius()) + "\"/>\n";
        }

        // Export walls
        for (const auto& w : ws) {
            xmlOutput += "\t<Wall Height=\"" + std::to_string(w.getHeight()) + "\">\n";

            // Export corners of the wall
            for (const auto& corner : w.getCorners()) {
                xmlOutput += "\t\t<Corner X=\"" + std::to_string(corner.getX()) +
                             "\" Y=\"" + std::to_string(corner.getY()) + "\"/>\n";
            }

            xmlOutput += "\t</Wall>\n";
        }

        xmlOutput += "</scene>\n";
        
        std::string filename = sceneName + ".xml";
        std::ofstream outFile(filename);
        if (outFile.is_open()) {
            outFile << xmlOutput;
            outFile.close();
            
            // Get the absolute path and print it
            std::filesystem::path absolutePath = std::filesystem::absolute(filename);
            std::cout << "XML file saved at: " << absolutePath.string() << std::endl;
        } else {
            std::cerr << "Failed to create file: " << filename << std::endl;
        }
    }
}
