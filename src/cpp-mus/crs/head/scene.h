//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_SCENE_H
#define CRS_SCENE_H

#include "pose.h"
#include "target.h"
#include "beacon.h"
#include "wall.h"
#include "vector"

class scene final {
private:
    std::vector<pose>& ss;
    std::vector<target>& ts;
    std::vector<beacon>& bs;
    std::vector<wall>& ws;
    scene(std::vector<pose>& s, std::vector<target>& t, std::vector<beacon>& b, std::vector<wall>& w)
        : ss(s), ts(t), bs(b), ws(w){}

public:
    class builder final {
        /*
         * inner builder for scene
         */
        private:
            std::vector<pose> spots_;
            std::vector<target> targets_;
            std::vector<beacon> beacons_;
            std::vector<wall> walls_;
        public:
            builder()= default;

            void addSpot(pose& s);
            void addTarget(target& t);
            void addBeacon(beacon& t);
            void addWall(wall w);

            scene build();

            // destructor
            virtual ~builder() = default;
    };

    // getters
    [[nodiscard]] beacon getBeacon(int i) const;
    [[nodiscard]] std::vector<beacon> getBeacons() const;
    [[nodiscard]] std::vector<target> getTargets() const;
    [[nodiscard]] target getTarget(int i) const;
    [[nodiscard]] std::vector<pose> getSpots() const;
    [[nodiscard]] pose getSpot(int i) const;

    [[nodiscard]] std::string toString() const;

    // destructor
    virtual ~scene() = default;


};
inline std::ostream& operator<<(std::ostream& os, const scene& b) {
    return os << b.toString();
}


#endif //CRS_SCENE_H
