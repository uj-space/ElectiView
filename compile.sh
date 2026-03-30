#!/bin/bash

echo "Compiling ELECTIVIEW..."

find src -name "*.java" > sources.txt

javac -d bin -cp "lib/sqlite-jdbc.jar:lib/flatlaf-3.2.5.jar" @sources.txt

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
else
    echo "Compilation failed!"
    exit 1
fi

rm sources.txt
