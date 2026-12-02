#!/usr/bin/env bash
set -euo pipefail

cd -- "$(dirname -- "$0")"

rm -rf -- build/classes
mkdir -p build/classes

javac -encoding UTF-8 -d build/classes src/main/java/devopsquiz/*.java

java -cp build/classes devopsquiz.DevOpsQuizApp --version
java -cp build/classes devopsquiz.DevOpsQuizApp --check
