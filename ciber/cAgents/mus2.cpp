#include "mus2.h"
#include "RobSock.h"

void readSensors()
{
    do { ReadSensors(); } while (GetStartButton() == false);
}

void wait(unsigned int n)
{
    while (n > 0) { readSensors(); n--; }
}
