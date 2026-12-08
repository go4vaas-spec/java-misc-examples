#!/bin/bash
# Compile and run examples. Usage: ./run.sh [ClassName]   (default: RunAll)
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -d out src/collections/*.java
java -cp out "collections.${1:-RunAll}"
