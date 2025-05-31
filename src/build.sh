# compile cpp code
make -C cpp-mus lib

# Save current directory
ORIGINAL_DIR="$(pwd)"

# Move to required subdirectory (replace 'compiler' with your actual subfolder)
cd "mus2Grammar" || {
    echo "Error: Failed to enter required subfolder 'compiler'"
    exit 1
}

# Run the ANTLR4 compiler from within the required subfolder
antlr4-build
STATUS=$?

# Return to the original directory
cd "$ORIGINAL_DIR" || exit 1STATUS=$?
