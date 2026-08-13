#!/bin/bash
LOG="/Users/zcy/Documents/AIPK/tmp/onecomponent-experiment-nocallbacks/experiment2_nocallbacks.log"
echo "=== Experiment 2 Progress ==="
echo "Time: $(date)"
echo "Components completed: $(grep -c 'Found .* leaks' "$LOG")"
echo "Components with non-zero leaks: $(grep 'Found [1-9].* leaks' "$LOG" | wc -l)"
echo "Solver exceptions: $(grep -c 'data flow analysis has failed' "$LOG")"
echo "AIOOBE: $(grep -c 'ArrayIndexOutOfBoundsException' "$LOG")"
echo "OOM: $(grep -c 'OutOfMemoryError' "$LOG")"
echo "Latest component:"
grep "Running data flow analysis.*component" "$LOG" | tail -1
echo "Non-zero leak details:"
grep "Found [1-9].* leaks" "$LOG"
echo "=== RSS ==="
ps -o rss= -p $(pgrep -f 'flowdroid.*nocallbacks') 2>/dev/null | awk '{printf "FlowDroid RSS: %.1f MB\n", $1/1024}'
