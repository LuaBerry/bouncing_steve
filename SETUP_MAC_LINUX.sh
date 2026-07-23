#!/bin/sh
set -eu

cd "$(dirname "$0")"

WRAPPER_DIR="gradle/wrapper"
WRAPPER_JAR="$WRAPPER_DIR/gradle-wrapper.jar"
WRAPPER_URL="https://services.gradle.org/distributions/gradle-9.5.1-wrapper.jar"
EXPECTED_SHA256="497c8c2a7e5031f6aa847f88104aa80a93532ec32ee17bdb8d1d2f67a194a9c7"

printf '%s\n' '============================================================'
printf '%s\n' 'Bouncing Steve 1.21.1 - first setup and build'
printf '%s\n' '============================================================'

if ! command -v java >/dev/null 2>&1; then
    echo '[ERROR] Java was not found. Install a JDK 21 and run this script again.' >&2
    exit 1
fi

java -version
mkdir -p "$WRAPPER_DIR"

if [ ! -f "$WRAPPER_JAR" ]; then
    echo 'Downloading the official Gradle wrapper JAR...'
    if command -v curl >/dev/null 2>&1; then
        curl -fL "$WRAPPER_URL" -o "$WRAPPER_JAR"
    elif command -v wget >/dev/null 2>&1; then
        wget -O "$WRAPPER_JAR" "$WRAPPER_URL"
    else
        echo '[ERROR] Install curl or wget, then run this script again.' >&2
        exit 1
    fi
fi

if command -v sha256sum >/dev/null 2>&1; then
    ACTUAL_SHA256=$(sha256sum "$WRAPPER_JAR" | awk '{print $1}')
elif command -v shasum >/dev/null 2>&1; then
    ACTUAL_SHA256=$(shasum -a 256 "$WRAPPER_JAR" | awk '{print $1}')
else
    echo '[ERROR] No SHA-256 checksum utility was found.' >&2
    exit 1
fi

if [ "$ACTUAL_SHA256" != "$EXPECTED_SHA256" ]; then
    echo '[ERROR] Gradle wrapper checksum did not match.' >&2
    echo "Expected: $EXPECTED_SHA256" >&2
    echo "Actual:   $ACTUAL_SHA256" >&2
    rm -f "$WRAPPER_JAR"
    exit 1
fi

chmod +x gradlew
./gradlew clean build

echo '============================================================'
echo 'BUILD SUCCESSFUL'
echo 'Mod JAR: build/libs/bouncing-steve-1.0.0.jar'
echo 'Do NOT install the file ending in -sources.jar.'
echo '============================================================'
