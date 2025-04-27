//
// Created by vcnt on 4/24/25.
//

#ifndef CRS_SCENE_H
#define CRS_SCENE_H

#include "spot.h"
#include "target.h"
#include "beacon.h"
#include "wall.h"
#include "vector"

class scene {
private:
    spot& sp;
    std::vector<target>& ts;
    std::vector<beacon>& bs;
    std::vector<wall>& ws;
    scene(spot& s, std::vector<target>& t, std::vector<beacon>& b, std::vector<wall>& w)
        : sp(s), ts(t), bs(b), ws(w){}

public:
    class builder{
        /*
         * inner builder for scene
         */
        private:
            spot* sp = nullptr; // each robot has only one spawn point
            std::vector<target> targets_;
            std::vector<beacon> beacons_;
            std::vector<wall> walls_;
        public:
            builder()= default;

            void setSpot(spot& s);
            void addTarget(target& t);
            void addTarget(std::vector<target>& t);
            void addBeacon(beacon& t);
            void addBeacon(std::vector<beacon>& t);
            void addWall(wall w);
            void addWall(std::vector<wall> w);

            scene build();

            // destructor
            virtual ~builder() = default;
    };

    // getters
    [[nodiscard]] beacon getBeaconNum(int i);
    [[nodiscard]] std::vector<beacon> getBeacons();
    [[nodiscard]] std::vector<target> getTargets();
    [[nodiscard]] target getTargetNum(int i);
    [[nodiscard]] spot getSpot();

    // destructor
    virtual ~scene() = default;


};


#endif //CRS_SCENE_H
