#!/usr/bin/env bash
# Compiles and runs the tests of every project. Exits non-zero on the first failure.
set -euo pipefail
for dir in */; do
  [ -f "$dir/Tests.java" ] || continue
  out=$(mktemp -d)
  javac -d "$out" "$dir"*.java
  java -cp "$out" Tests
done
echo "All projects passed."
