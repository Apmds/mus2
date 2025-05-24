#include "musUtils.h"
#include <iostream>

std::string read(const std::string& prompt) {
    std::string input;
    std::cout << prompt;
    std::cin >> input;
    return input;
}
