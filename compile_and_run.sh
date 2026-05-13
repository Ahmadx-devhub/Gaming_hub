#!/bin/bash

# ============================================================
# GameVerse Hub - Compilation and Run Script for macOS/Linux
# ============================================================
# 
# This script automates the compilation and execution
# of the GameVerse Hub application.
#
# Usage: ./compile_and_run.sh
#
# Features:
# - Automatic compilation
# - Error checking
# - Progress feedback
# - Runs application on success
# ============================================================

set -e  # Exit on error

# Color codes for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Project configuration
PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
SOURCE_DIR="$PROJECT_DIR/src"
BUILD_DIR="$PROJECT_DIR/bin"
MAIN_CLASS="com.gamereverse.hub.Main"

# Print with colors
print_header() {
    echo -e "${BLUE}════════════════════════════════════════════════════${NC}"
    echo -e "${BLUE}  $1${NC}"
    echo -e "${BLUE}════════════════════════════════════════════════════${NC}"
}

print_success() {
    echo -e "${GREEN}✓ $1${NC}"
}

print_error() {
    echo -e "${RED}✗ $1${NC}"
}

print_warning() {
    echo -e "${YELLOW}⚠ $1${NC}"
}

print_info() {
    echo -e "${BLUE}ℹ $1${NC}"
}

# Main execution
main() {
    print_header "GameVerse Hub - Build & Run"
    
    # Check if Java is installed
    print_info "Checking Java installation..."
    if ! command -v java &> /dev/null; then
        print_error "Java is not installed. Please install Java 8 or higher."
        exit 1
    fi
    
    # Check Java version
    JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | cut -d. -f1)
    print_success "Java version $JAVA_VERSION found"
    
    # Create build directory
    print_info "Creating build directory..."
    mkdir -p "$BUILD_DIR"
    print_success "Build directory ready: $BUILD_DIR"
    
    # Check source files exist
    print_info "Checking source files..."
    if [ ! -d "$SOURCE_DIR" ]; then
        print_error "Source directory not found: $SOURCE_DIR"
        exit 1
    fi
    
    FILE_COUNT=$(find "$SOURCE_DIR" -name "*.java" | wc -l)
    print_success "Found $FILE_COUNT Java source files"
    
    # Compile
    print_header "Compiling Project"
    echo -e "${YELLOW}This may take a few moments...${NC}\n"
    
    if javac -d "$BUILD_DIR" -sourcepath "$SOURCE_DIR" \
             $(find "$SOURCE_DIR" -name "*.java") 2>&1; then
        print_success "Compilation successful!"
        echo ""
        
        # Count compiled classes
        CLASS_COUNT=$(find "$BUILD_DIR" -name "*.class" | wc -l)
        print_info "Generated $CLASS_COUNT .class files"
    else
        print_error "Compilation failed!"
        echo ""
        print_error "Please check the error messages above."
        exit 1
    fi
    
    # Verify application can launch
    print_header "Verifying Build"
    
    print_info "Checking main class..."
    if [ -f "$BUILD_DIR/com/gamereverse/hub/Main.class" ]; then
        print_success "Main class found"
    else
        print_error "Main class not found - build may be incomplete"
        exit 1
    fi
    
    # Ask user before running
    print_header "Ready to Launch"
    print_success "Build complete and verified!"
    echo ""
    read -p "Launch GameVerse Hub now? (y/n) " -n 1 -r
    echo
    
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        print_header "Starting GameVerse Hub"
        echo ""
        echo -e "${GREEN}Launching application...${NC}"
        print_info "Log output:"
        echo "─────────────────────────────────────"
        
        # Run application
        java -cp "$BUILD_DIR" "$MAIN_CLASS"
        
        echo "─────────────────────────────────────"
        print_success "Application closed"
    else
        print_info "Application launch cancelled"
        echo ""
        print_info "To run manually, execute:"
        echo "  java -cp $BUILD_DIR $MAIN_CLASS"
    fi
    
    print_header "Build Summary"
    echo ""
    print_success "Project compiled: $BUILD_DIR"
    print_success "Source files: $FILE_COUNT"
    print_success "Output classes: $CLASS_COUNT"
    echo ""
    print_info "Next time, run: ./compile_and_run.sh"
    echo ""
}

# Run main function
main
exit 0
