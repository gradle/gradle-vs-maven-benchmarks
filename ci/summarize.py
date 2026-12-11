#!/usr/bin/env python3
"""Collects the hyperfine results of all jobs into results.csv and summary.md. Python 3 standard library only.

Usage: python3 ci/summarize.py <results-dir> [<out-dir>]
  <results-dir>: holds <project>/repeat-<n>/ from each job (env.properties, cells/<scenario>-<config>/...)
  <out-dir>:     where results.csv and summary.md go (default: <results-dir>)

results.csv has one row per measured build. summary.md leads with the Gradle/Maven ratios (default vs default, tuned
vs tuned) per job: each job runs every configuration on one VM, so its ratio holds across runner CPU models. Then, per
project, scenario, configuration and runner CPU model, the median and min-max over the measured builds, the range of
the per-job medians and the largest within-job spread: absolute times differ by CPU model, so they are never pooled
across models. Then the runner specs.
"""
import csv
import datetime
import glob
import json
import os
import statistics
import sys

SCENARIOS = {"s2": "S2 clean build with tests", "s3": "S3 no-op build", "s4": "S4 change in a leaf class",
             "s5": "S5 change in a core class", "s6": "S6 API change in a core class", "s7": "S7 change in a test",
             "s3-warm": "S3 no-op build, warm daemon", "s4-warm": "S4 change in a leaf class, warm daemon",
             "s5-warm": "S5 change in a core class, warm daemon", "s6-warm": "S6 API change in a core class, warm daemon",
             "s7-warm": "S7 change in a test, warm daemon",
             "s8": "S8 fresh checkout, local build cache",
             "s8-jars": "S8, Maven default cache config (restores JARs only)", "s9": "S9 cold first build"}
CONFIGS = ["gradle-default", "gradle-tuned", "maven4-default", "maven4-tuned", "maven39-default", "maven39-tuned"]
CONFIG_NAMES = {"gradle-default": "Gradle default", "gradle-tuned": "Gradle tuned",
                "maven4-default": "Maven 4 default", "maven4-tuned": "Maven 4 tuned",
                "maven39-default": "Maven 3.9 default", "maven39-tuned": "Maven 3.9 tuned"}
MAVEN_LINES = {"maven4": "Maven 4", "maven39": "Maven 3.9"}  # a run compares Gradle with one line (MAVEN_LINE)
PROJECTS = ["spring-petclinic", "medium", "jhipster-sqlfull"]


def props(path):
    out = {}
    if os.path.exists(path):
        with open(path) as f:
            for line in f:
                if "=" in line:
                    k, v = line.rstrip("\n").split("=", 1)
                    out[k] = v
    return out


def measurements(path):
    """(wall, exit_code) per measured run, for hyperfine JSON schema 1 (1.x) and 2 (2.x). User and system time are
    left out: for Gradle they cover only the client, not the daemon that does the work, so they aren't comparable."""
    r = json.load(open(path))["results"][0]
    if "measurements" in r:
        return [(m["time_wall_clock"]["value"], m.get("exit_code")) for m in r["measurements"]]
    codes = r.get("exit_codes") or [None] * len(r["times"])
    return list(zip(r["times"], codes))


def times(path):
    """(start, end) epoch pairs, one per build including untimed warm-ups, in order."""
    starts, ends = [], []
    if os.path.exists(path):
        for line in open(path):
            kind, _, ts = line.strip().partition("\t")
            (starts if kind == "start" else ends).append(float(ts))
    return list(zip(starts, ends))


def iso(ts):
    return datetime.datetime.fromtimestamp(ts, datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%S.%fZ")[:-4] + "Z"


def fmt(x):
    return "–" if x is None else f"{x:.1f}"


def main():
    src = sys.argv[1]
    out = sys.argv[2] if len(sys.argv) > 2 else src
    os.makedirs(out, exist_ok=True)
    rows, jobs = [], {}
    for cp in sorted(glob.glob(os.path.join(src, "*", "repeat-*", "cells", "*", "cell.properties"))):
        cdir = os.path.dirname(cp)
        jdir = os.path.dirname(os.path.dirname(cdir))
        hj = os.path.join(cdir, "hyperfine.json")
        if not os.path.exists(hj) or os.path.getsize(hj) == 0:  # a cell whose build failed leaves no or empty JSON
            if os.path.exists(hj):
                print(f"skipping {cdir}: empty hyperfine.json (build failed)", file=sys.stderr)
            continue
        c, env = props(cp), props(os.path.join(jdir, "env.properties"))
        jobs[jdir] = env
        warm = int(c.get("warmups", 0))
        tp = times(os.path.join(cdir, "times.tsv"))
        for i, (wall, code) in enumerate(measurements(hj), 1):
            se = tp[warm + i - 1] if warm + i - 1 < len(tp) else (None, None)
            rows.append({
                "project": c["project"], "repeat": int(c["repeat"]), "scenario": c["scenario"], "config": c["config"],
                "run": i, "wall_s": round(wall, 3),
                "exit_code": "" if code is None else code,
                "start_utc": iso(se[0]) if se[0] else "", "end_utc": iso(se[1]) if se[1] else "",
                "command": c.get("command", ""),
                "nproc": env.get("nproc", ""), "cpu_model": env.get("cpu_model", ""),
                "mem_total_mb": env.get("mem_total_mb", ""), "runner_image": env.get("runner_image_os", ""),
                "runner_image_version": env.get("runner_image_version", ""),
                "github_run_id": env.get("github_run_id", ""),
            })
    if not rows:
        sys.exit(f"no results under {src}")
    fields = list(rows[0])
    with open(os.path.join(out, "results.csv"), "w", newline="") as f:
        w = csv.DictWriter(f, fieldnames=fields)
        w.writeheader()
        w.writerows(rows)

    # Group: (project, scenario, config) -> repeat -> [wall]; the CPU model of each job (project, repeat)
    g, cpu = {}, {}
    for r in rows:
        g.setdefault((r["project"], r["scenario"], r["config"]), {}).setdefault(r["repeat"], []).append(r["wall_s"])
        cpu[(r["project"], r["repeat"])] = r["cpu_model"] or "unknown CPU"

    def order(xs, ref):
        return sorted(xs, key=lambda x: (ref.index(x) if x in ref else len(ref), x))

    md = ["# Gradle vs Maven on GitHub Actions", ""]
    run_ids = sorted({e.get("github_run_id", "") for e in jobs.values()} - {""})
    md.append(f"{len(jobs)} jobs, {len(rows)} measured builds"
              + (f", workflow run {', '.join(run_ids)}" if run_ids else "") + ". Times in seconds, wall clock.")
    md.append("")
    projects = order({k[0] for k in g}, PROJECTS)
    md += ["## Gradle/Maven ratios", "",
           "Gradle median time divided by Maven median time; below 1 means Gradle is faster. "
           "Overall: ratio of the medians over all builds. Per job: the same ratio within each job (same VM), "
           "median and min–max over jobs.", "",
           "| Project | Scenario | Pair | Overall | Per job median | Per job min–max | Jobs |",
           "|---|---|---|---:|---:|---:|---:|"]
    for p in projects:
        for s in order({k[1] for k in g if k[0] == p}, list(SCENARIOS)):
            pairs = []
            for ml, mname in MAVEN_LINES.items():
                if s == "s8-jars":  # Gradle's S8 against Maven's JARs-only S8
                    pairs.append((f"tuned vs tuned, {mname}", (p, "s8", "gradle-tuned"), (p, s, f"{ml}-tuned")))
                else:
                    pairs += [(f"default vs default, {mname}", (p, s, "gradle-default"), (p, s, f"{ml}-default")),
                              (f"tuned vs tuned, {mname}", (p, s, "gradle-tuned"), (p, s, f"{ml}-tuned"))]
            for pair, gk, mk in pairs:
                if gk not in g or mk not in g:
                    continue
                ga = statistics.median([v for vs in g[gk].values() for v in vs])
                ma = statistics.median([v for vs in g[mk].values() for v in vs])
                per = [statistics.median(g[gk][j]) / statistics.median(g[mk][j]) for j in sorted(set(g[gk]) & set(g[mk]))]
                md.append(f"| {p} | {SCENARIOS.get(s, s)} | {pair} | {ga / ma:.2f} | "
                          f"{statistics.median(per):.2f} | {min(per):.2f}–{max(per):.2f} | {len(per)} |")
    md.append("")

    for p in projects:
        md += [f"## {p}", "",
               "| Scenario | Config | Runner CPU | Jobs | Builds | Median | Min–max | Job medians | Max within-job spread |",
               "|---|---|---|---:|---:|---:|---:|---:|---:|"]
        for s in order({k[1] for k in g if k[0] == p}, list(SCENARIOS)):
            for cfg, model in [(c, m) for c in order({k[2] for k in g if k[:2] == (p, s)}, CONFIGS)
                               for m in sorted({cpu[(p, j)] for j in g[(p, s, c)]})]:
                per_job = {j: vs for j, vs in g[(p, s, cfg)].items() if cpu[(p, j)] == model}
                allv = [v for vs in per_job.values() for v in vs]
                meds = [statistics.median(vs) for vs in per_job.values()]
                spread = max((max(vs) - min(vs)) / statistics.median(vs) for vs in per_job.values())
                md.append(f"| {SCENARIOS.get(s, s)} | {CONFIG_NAMES.get(cfg, cfg)} | {model} | {len(per_job)} | {len(allv)} | "
                          f"{fmt(statistics.median(allv))} | {fmt(min(allv))}–{fmt(max(allv))} | "
                          f"{fmt(min(meds))}–{fmt(max(meds))} | {spread:.1%} |")
        md.append("")

    md += ["## Runners", "", "| OS | Image | CPU | vCPU | Memory (GB) | Java | Maven | Gradle | hyperfine | Jobs |",
           "|---|---|---|---:|---:|---|---|---|---|---:|"]
    specs = {}
    for e in jobs.values():
        key = (e.get("os_release", ""), " ".join(x for x in (e.get("runner_image_os", ""), e.get("runner_image_version", "")) if x),
               e.get("cpu_model", ""), e.get("nproc", ""),
               f"{int(e['mem_total_mb']) / 1024:.1f}" if e.get("mem_total_mb", "").isdigit() else "",
               e.get("java_version", ""), e.get("maven_version", "").replace("Apache Maven ", "").split(" (")[0],
               e.get("gradle_version", ""), e.get("hyperfine_version", "").replace("hyperfine ", ""))
        specs[key] = specs.get(key, 0) + 1
    for key, n in sorted(specs.items()):
        md.append("| " + " | ".join(key) + f" | {n} |")
    md.append("")
    with open(os.path.join(out, "summary.md"), "w") as f:
        f.write("\n".join(md))
    print(f"wrote {os.path.join(out, 'results.csv')} ({len(rows)} builds) and {os.path.join(out, 'summary.md')}")


if __name__ == "__main__":
    main()
