#include "musUtils.h"
#include <iostream>

// Dependencies for simulation
#include "Mus2.h"
#include "RobSock.h"
#include "../src/crs/head/all.h"

std::string MusUtils::read(const std::string& prompt) {
    std::string input;
    std::cout << prompt;
    std::cin >> input;
    return input;
}

void MusUtils::readSensors() {
    do {
        ReadSensors();
    } while (GetStartButton() == false);
}

void MusUtils::wait(unsigned int n) {
    while (n > 0) {
        readSensors();
        n--;
    }
}

