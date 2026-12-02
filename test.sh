#!/usr/bin/env bash
set -euo pipefail

cd -- "$(dirname -- "$0")"

shopt -s nullglob
junit_jars=(lib/junit-platform-console-standalone*.jar)
if (( ${#junit_jars[@]} != 1 )); then
    printf 'Un seul JAR junit-platform-console-standalone*.jar est attendu dans lib/ (%s trouvé(s)).\n' \
        "${#junit_jars[@]}" >&2
    exit 1
fi
junit_jar="${junit_jars[0]}"

rm -rf -- build/classes build/test-classes
mkdir -p build/classes build/test-classes

javac -encoding UTF-8 -d build/classes src/main/java/devopsquiz/*.java
javac -encoding UTF-8 -cp "build/classes:$junit_jar" -d build/test-classes src/test/java/devopsquiz/*.java

java -jar "$junit_jar" execute \
    --class-path build/classes:build/test-classes \
    --scan-class-path \
    --fail-if-no-tests
