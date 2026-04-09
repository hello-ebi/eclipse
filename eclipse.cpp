#include <iostream>
#include <fstream>
#include <thread>
#include <chrono>

int main() {
    std::ifstream file("eclipseAscii.txt");
    char c;

    while (file.get(c)) {
        std::cout << c << std::flush;
        std::this_thread::sleep_for(std::chrono::milliseconds(1));
    }

    return 0;
}