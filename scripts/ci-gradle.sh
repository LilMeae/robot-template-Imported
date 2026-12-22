#!/usr/bin/env bash
# Run a Gradle task with a small retry for transient wrapper download failures.
#
#   ./scripts/ci-gradle.sh spotlessCheck
#   ./scripts/ci-gradle.sh build

set -euo pipefail

if [ "$#" -eq 0 ]; then
  echo "usage: $0 <gradle-task> [args...]" >&2
  exit 2
fi

MAX_ATTEMPTS=3

for attempt in $(seq 1 "$MAX_ATTEMPTS"); do
  set +e
  output="$(./gradlew "$@" 2>&1)"
  status=$?
  set -e

  printf '%s\n' "$output"

  if [ "$status" -eq 0 ]; then
    exit 0
  fi

  if printf '%s\n' "$output" | grep -qE \
    'Downloading https://services\.gradle\.org|Server returned HTTP response code: 50[0-9]|Read timed out'; then
    echo "Transient Gradle distribution failure (attempt $attempt/$MAX_ATTEMPTS); retrying..." >&2
    sleep 15
    continue
  fi

  exit "$status"
done

exit 1