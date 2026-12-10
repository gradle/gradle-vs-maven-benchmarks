#!/usr/bin/env python3
"""Changes a Java source file for S4-S7, differently on every call. Called by ci/prepare-build.sh (untimed).

Usage: python3 -I ci/mutate.py <abi|nonabi> <file>
  nonabi  adds a private static method: the class's API is unchanged.
  abi     adds a public static method: the class's API changes, so dependents recompile.
The method goes before the file's last closing brace (the top-level class). Same kinds of change as gradle-profiler's
apply-non-abi-change-to / apply-abi-change-to, not the same code.
"""
import sys
import time

kind, path = sys.argv[1], sys.argv[2]
if kind not in ("abi", "nonabi"):
    sys.exit(f"unknown change kind {kind}")
src = open(path).read()
end = src.rstrip().rfind("}")
if end < 0:
    sys.exit(f"no closing brace in {path}")
n = time.time_ns()
visibility, name = ("public", "benchAbiChange") if kind == "abi" else ("private", "benchChange")
method = f"    {visibility} static int {name}{n}() {{ return {n % 1000003}; }}\n"
with open(path, "w") as f:
    f.write(src[:end] + method + src[end:])
