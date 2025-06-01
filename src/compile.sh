#!/bin/bash
# compile mus to cpp

# Usage function
print_usage() {
    echo "Usage: $0 [options] <source_file>"
    echo ""
    echo "Options:"
    echo "  -h        Show this help message and exit"
    echo ""
    echo "Arguments:"
    echo "  <source_file>   Path to the source file (.mus)"
}

# Check if -h flag is passed
if [[ "$1" == "-h" ]]; then
    print_usage
    exit 0
fi

# Check if an argument is provided
if [[ $# -ne 1 ]]; then
    echo "Error: No input file provided."
    print_usage
    exit 1
fi

SOURCE_FILE="$1"

# Absolute path of the source file
ABS_SOURCE_FILE="$(realpath "$SOURCE_FILE" 2>/dev/null)"
if [[ $? -ne 0 ]]; then
    echo "Error: Failed to resolve path to '$SOURCE_FILE'"
    exit 1
fi

# Validate file existence
if [[ ! -f "$ABS_SOURCE_FILE" ]]; then
    echo "Error: File '$ABS_SOURCE_FILE' not found."
    exit 1
fi

# Validate file extension
EXT="${ABS_SOURCE_FILE##*.}"
if [[ "$EXT" != "mus" ]]; then
    echo "Error: Unsupported file extension '.$EXT'. Must be .mus"
    exit 1
fi

# Save current directory
ORIGINAL_DIR="$(pwd)"
BASENAME="$(basename "$ABS_SOURCE_FILE" .mus)"

# Ensure output directory exists
mkdir -p "$ORIGINAL_DIR/cagent"

OUTPUT_FILE="${ORIGINAL_DIR}/cagent/${BASENAME}.cpp"

# Move to required subdirectory
cd "mus2Grammar" || {
    echo "Error: Failed to enter required subfolder 'mus2Grammar'"
    exit 1
}

# Run the ANTLR4 compiler
java mus2Main "$ABS_SOURCE_FILE"
STATUS=$?

# Return to the original directory
cd "$ORIGINAL_DIR" || exit 1

# Final output
if [[ $STATUS -eq 0 ]]; then
    echo "Compilation successful: $OUTPUT_FILE"
    exit 0
else
    echo "Compilation failed with status $STATUS."
    rm -f "$OUTPUT_FILE"
    exit $STATUS
fi

