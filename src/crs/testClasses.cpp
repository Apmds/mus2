//
// Created by vcnt on 4/24/25.
//
#include <iostream>
#include <vector>
#include "head/scene.h"  // Include the header for your scene class
#include "head/spot.h"
#include "head/target.h"
#include "head/beacon.h"
int main() {
    try {
        // Create points
        std::pair<float, float> spawnPos = {1.0f, 2.0f};
        point spawnPoint(spawnPos);

        std::pair<float, float> targetPos1 = {3.0f, 4.0f};
        point pt1(targetPos1);

        std::pair<float, float> targetPos2 = {5.0f, 6.0f};
        point pt2(targetPos2);

        std::pair<float, float> beaconPos1 = {7.0f, 8.0f};
        point bp1(beaconPos1);

        std::pair<float, float> beaconPos2 = {9.0f, 10.0f};
        point bp2(beaconPos2);

        // Create objects
        spot s(spawnPoint, 90.0f);
        target t1(pt1, 0.5f);
        target t2(pt2, 0.7f);
        beacon b1(bp1, 1.5f);
        beacon b2(bp2, 2.0f);

        // Use builder to construct the scene
        scene::builder builder;
        builder.setSpot(s);
        builder.addTarget(t1);
        builder.addTarget(t2);
        builder.addBeacon(b1);
        builder.addBeacon(b2);

        scene myScene = builder.build();

        // Output spot info
        auto sp = myScene.getSpot();
        auto pos = sp.getPoint().getPosition();
        std::cout << "Spot: (" << pos.first << ", " << pos.second << ") facing " << sp.getFacing() << "°\n";

        // Output targets
        auto targets = myScene.getTargets();
        std::cout << "\nTargets:\n";
        for (int i = 0; i < targets.size(); ++i) {
            auto tp = targets[i].getPoint().getPosition();
            std::cout << " - Target " << i << ": (" << tp.first << ", " << tp.second << ") radius = " << targets[i].getRadius() << '\n';
        }

        // Output beacons
        auto beacons = myScene.getBeacons();
        std::cout << "\nBeacons:\n";
        for (int i = 0; i < beacons.size(); ++i) {
            auto bp = beacons[i].getPoint().getPosition();
            std::cout << " - Beacon " << i << ": (" << bp.first << ", " << bp.second << ") height = " << beacons[i].getHeight() << '\n';
        }

    } catch (const std::exception& e) {
        std::cerr << "Exception: " << e.what() << '\n';
    }

    return 0;
}