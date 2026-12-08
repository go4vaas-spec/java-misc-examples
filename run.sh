#!/bin/bash
# Compile and run examples.
# Usage: ./run.sh                          -> collections.RunAll
#        ./run.sh MapExamples              -> collections.MapExamples
#        ./run.sh streams.CollectorsExamples
#        ./run.sh streams.RunAllStreams
set -e
cd "$(dirname "$0")"
rm -rf out && mkdir -p out
javac -d out $(find src -name '*.java')
CLASS="${1:-RunAll}"
case "$CLASS" in *.*) ;; *) CLASS="collections.$CLASS" ;; esac
java -cp out "$CLASS"
