#!/bin/bash

# === Cleanup function ===
quit() {
    sleep 1
    killall --quiet simulator Viewer a1
    sleep 0.5
}

trap quit SIGINT SIGTERM

# === Help function ===
printHelp() {
    echo "USAGE: $0 <file.cpp>"
    echo ""
    echo "Compiles the given .cpp file, runs it as an agent,"
    echo "and launches the simulator and viewer with default scene 'scn-1'."
}

# === Argument validation ===
if [[ $# -ne 1 ]]; then
    echo -e "\e[31;1mError: Exactly one argument expected.\e[0m"
    printHelp
    exit 1
fi

cpp_file="$1"

if [[ "$cpp_file" == "-h" || "$cpp_file" == "--help" ]]; then
    printHelp
    exit 0
fi

if [[ ! -f "$cpp_file" ]]; then
    echo -e "\e[31;1mError: File '$cpp_file' not found.\e[0m"
    exit 1
fi

# === Check required library ===
if [[ ! -f "cpp-mus/libmuscore.a" ]]; then
    echo "Library cpp-mus/libmuscore.a not found. Please build it first."
    exit 1
fi

# === Compile the C++ file ===
output="${cpp_file%.cpp}.o"
g++ -Wall -ggdb -pthread -std=gnu++17 \
    -I/usr/local/include/antlr4-runtime \
    -I cpp-mus -I cpp-mus/crs -I cpp-mus/crs/body \
    -L cpp-mus -o "$output" "$cpp_file" \
    -lmuscore -lRobSock -lantlr4-runtime \
    -Wl,-rpath,"$PWD/cpp-mus"

if [[ $? -ne 0 ]]; then
    echo -e "\e[31;1mCompilation failed.\e[0m"
    exit 1
fi

# === Scene files ===
scn="scn-1"
cfg="../scenes/$scn.xml"
lab="../scenes/${scn}-lab.xml"
grd="../scenes/${scn}-grd.xml"

# Check existence in ../ciber/scenes but use ../scenes in command
if [[ ! -f "../ciber/scenes/$scn.xml" || ! -f "../ciber/scenes/${scn}-lab.xml" || ! -f "../ciber/scenes/${scn}-grd.xml" ]]; then
    echo -e "\e[31;1mScene files for '$scn' not found in ../ciber/scenes/\e[0m"
    exit 1
fi

# === Launch simulator ===
(cd ../ciber/bin; ./simulator --param "$cfg" --beacon --gps) &
sleep 1

# === Launch viewer ===
(cd ../ciber/bin; ./Viewer --autoconnect) &
sleep 1

# === Set LD_LIBRARY_PATH and run agent ===
export LD_LIBRARY_PATH="$PWD/cpp-mus:$LD_LIBRARY_PATH"
echo "Running: $output"
echo "---------------------------------------------------------------------------------\n\n"
"$output"

read -p "Press ENTER to terminate..."
quit

