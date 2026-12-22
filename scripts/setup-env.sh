#!/usr/bin/env bash
# Source this file to use the project's JDK 25.
#
#   source scripts/setup-env.sh
#
# The script first respects an existing JAVA_HOME if it is JDK 25. Otherwise it
# prefers the JDK bundled with WPILib 2027, then searches common JDK 25
# locations used by Temurin and Linux package installs.

is_jdk_25() {
  [ -x "$1/bin/java" ] && "$1/bin/java" -version 2>&1 | grep -q 'version "25[."]'
}

if [ -n "${JAVA_HOME:-}" ] && is_jdk_25 "$JAVA_HOME"; then
  echo "Using existing JAVA_HOME: $JAVA_HOME"
else
  if [ -n "${JAVA_HOME:-}" ]; then
    echo "Ignoring JAVA_HOME because it is not JDK 25: $JAVA_HOME" >&2
  fi
  # Do not keep an unusable JAVA_HOME around if the search below fails.
  unset JAVA_HOME
  for candidate in \
    "${XDG_DATA_HOME:-$HOME/.local/share}/wpilib/2027/jdk/25" \
    "$HOME/wpilib/2027/jdk/25" \
    "${PUBLIC:-/c/Users/Public}/wpilib/2027/jdk/25" \
    "$HOME/.jdks/temurin-25" \
    "$HOME/.jdks/jdk-25" \
    "/usr/lib/jvm/java-25-openjdk-amd64" \
    "/usr/lib/jvm/temurin-25-jdk-amd64"; do
    if is_jdk_25 "$candidate"; then
      export JAVA_HOME="$candidate"
      break
    fi
  done
fi

unset -f is_jdk_25

if [ -z "${JAVA_HOME:-}" ]; then
  echo "ERROR: JDK 25 was not found." >&2
  echo "Install WPILib 2027 or set JAVA_HOME to a JDK 25 installation." >&2
  return 1 2>/dev/null || exit 1
fi

# PATH needs a POSIX path in Git Bash, where JAVA_HOME may be a Windows path.
if command -v cygpath >/dev/null 2>&1; then
  export PATH="$(cygpath -u "$JAVA_HOME")/bin:$PATH"
else
  export PATH="$JAVA_HOME/bin:$PATH"
fi
java -version
