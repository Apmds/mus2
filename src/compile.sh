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
    echo "  <source_file>   Path to the source file (.csh, .iml, .mus)"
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

# Validate file existence
if [[ ! -f "$SOURCE_FILE" ]]; then
    echo "Error: File '$SOURCE_FILE' not found."
    exit 1
fi

# Validate file extension
EXT="${SOURCE_FILE##*.}"
if [[ "$EXT" != "mus" ]]; then
    echo "Error: Unsupported file extension '.$EXT'. Must be .mus"
    exit 1
fi


#--------------------------
# Save current directory
ORIGINAL_DIR="$(pwd)"
OUTPUT_FILE="${ORIGINAL_DIR}/${SOURCE_FILE%.*}.cpp"

# Move to required subdirectory (replace 'compiler' with your actual subfolder)
cd "mus2Grammar" || {
    echo "Error: Failed to enter required subfolder 'compiler'"
    exit 1
}

# Run the ANTLR4 compiler from within the required subfolder
java "mus2Main.java" "$ORIGINAL_DIR/$SOURCE_FILE" > "$OUTPUT_FILE"
STATUS=$?

# Return to the original directory
cd "$ORIGINAL_DIR" || exit 1STATUS=$?

if [[ $STATUS -eq 0 ]]; then
    echo "Compilation successful: $OUTPUT_FILE"
    exit 0
else
    echo "Compilation failed with status $STATUS."
    # Optionally remove incomplete output
    rm -f "$OUTPUT_FILE"
    exit $STATUS
fi

