#!/usr/bin/env bash
# Run the same verification gates that CI runs.
#
#   ./scripts/verify.sh
#
# The script stops at the first failure and prints the failing command.

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

# shellcheck source=scripts/setup-env.sh
source "$SCRIPT_DIR/setup-env.sh"

./gradlew spotlessCheck
./gradlew test
./gradlew build