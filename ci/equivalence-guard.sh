#!/usr/bin/env bash
# Equivalence guard, run after S2: the Gradle and Maven builds must execute the same tests.
# Usage: ci/equivalence-guard.sh <gradle-work-copy> <maven-work-copy>
# Reads the JUnit XML reports of the last build in each work copy (Gradle: **/build/test-results/*/TEST-*.xml;
# Maven: **/target/surefire-reports/TEST-*.xml and **/target/failsafe-reports/TEST-*.xml) and compares the number of
# test executions per test class, keyed by simple class name: surefire reports ArchUnit tests without their package.
# Exits 1 if they differ, if the skipped totals differ, if any test failed or errored, or if no tests ran. Same per-class key as the local checks.
set -euo pipefail
python3 -I - "$1" "$2" <<'EOF'
import glob, os, sys
import xml.etree.ElementTree as ET

def reports(root, patterns):
    files = []
    for p in patterns:
        files += glob.glob(os.path.join(root, "**", p), recursive=True)
    return sorted(set(files))

def counts(files):
    per_class, totals = {}, {"tests": 0, "failures": 0, "errors": 0, "skipped": 0}
    for f in files:
        r = ET.parse(f).getroot()
        for k in totals:
            totals[k] += int(r.get(k, 0) or 0)
        for tc in r.iter("testcase"):
            c = (tc.get("classname") or "").rsplit(".", 1)[-1]
            per_class[c] = per_class.get(c, 0) + 1
    return per_class, totals

g_dir, m_dir = sys.argv[1], sys.argv[2]
g_files = reports(g_dir, ["build/test-results/*/TEST-*.xml"])
m_files = reports(m_dir, ["target/surefire-reports/TEST-*.xml", "target/failsafe-reports/TEST-*.xml"])
g, gt = counts(g_files)
m, mt = counts(m_files)
print(f"Gradle {g_dir}: {len(g_files)} report files, {len(g)} test classes, {gt}")
print(f"Maven  {m_dir}: {len(m_files)} report files, {len(m)} test classes, {mt}")
diff = sorted(c for c in set(g) | set(m) if g.get(c) != m.get(c))
for c in diff[:50]:
    print(f"  {c}: Gradle {g.get(c)}, Maven {m.get(c)}")
if len(diff) > 50:
    print(f"  ... {len(diff) - 50} more")
failed = gt["failures"] + gt["errors"] + mt["failures"] + mt["errors"]
same_skipped = gt["skipped"] == mt["skipped"]
ok = not diff and same_skipped and failed == 0 and gt["tests"] > 0
print(f"executions per test class identical: {not diff}; skipped identical: {same_skipped}; failures+errors: {failed}")
print("RESULT:", "PASS" if ok else "FAIL")
sys.exit(0 if ok else 1)
EOF
