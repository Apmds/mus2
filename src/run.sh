#!/bin/bash
# run .cpp using the library

# get file from $1
if [ -z "$1" ]; then
  echo "Usage: $0 <file.cpp>"
  exit 1
fi

FILE="$1"

# verify if cpp lib exists ( cpp-mus/libmuscore.a)
if [ ! -f "cpp-mus/libmuscore.a" ]; then
  echo "Library cpp-mus/libmuscore.a not found. Please build the library first using build.sh."
  exit 1
fi

# compile the cpp file using the library
OUTFILE="${FILE%.cpp}.o"
g++ -Wall -ggdb -pthread -std=gnu++17 \
  -I/usr/local/include/antlr4-runtime \
  -I cpp-mus -I cpp-mus/crs -I cpp-mus/crs/body \
  -L cpp-mus -o "$OUTFILE" "$FILE" \
  -lmuscore -lRobSock -lantlr4-runtime \
  -Wl,-rpath,"$PWD/cpp-mus"

# check if compilation was successful
if [ $? -ne 0 ]; then
  echo "Compilation failed."
  exit 1
fi

# Set the library path to include cpp-mus directory
export LD_LIBRARY_PATH="$PWD/cpp-mus:$LD_LIBRARY_PATH"
echo "Running with LD_LIBRARY_PATH=$LD_LIBRARY_PATH"

# run the compiled file
"./$OUTFILE"