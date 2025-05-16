#include "Mus2.h"
#include "RobSock.h"
#include "../src/crs/head/all.h"

class Mus2 {
    void readSensors()
    {
        do { ReadSensors(); } while (GetStartButton() == false);
    }

    void wait(unsigned int n)
    {
        while (n > 0) { readSensors(); n--; }
    }
};
