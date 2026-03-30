#!/bin/bash

if [ ! -d "bin" ]; then
    echo "Compiling first..."
    bash compile.sh
fi

echo "Starting ELECTIVIEW with FlatLaf Dark Theme..."
java -cp "bin:lib/sqlite-jdbc.jar:lib/flatlaf-3.2.5.jar" electiview.Main
