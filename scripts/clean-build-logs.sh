#!/usr/bin/env bash
# MT_SW: every build and test leaves a folder of detailed logs in build/logs and nothing removes them (they grew to
# 16 GB). This deletes those older than 3 days. The summary files (testBuild.log, testFull.log, ...) stay.
dir="$(dirname "$0")/../build/logs"
[ -d "$dir" ] || exit 0
find "$dir" -mindepth 1 -maxdepth 1 -type d -name 'amper_*' -mtime +3 -exec rm -rf {} + 2>/dev/null
exit 0
