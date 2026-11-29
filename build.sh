#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")"
mkdir -p out
find Abdullah Hamza Masroor tests -name '*.java' -print0 | xargs -0 javac --release 17 -d out
