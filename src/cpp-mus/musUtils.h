#ifndef MUSUTILS_H
#define MUSUTILS_H

#include <string>

class MusUtils {
public:
    // Reads a string from input after printing a prompt
    static std::string read(const std::string& prompt);

    // Waits for the start button and updates sensors
    static void readSensors();

    // Waits for n cycles, updating sensors each cycle
    static void wait(unsigned int n);
};

#endif // MUSUTILS_H


