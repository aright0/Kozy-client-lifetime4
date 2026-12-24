#!/bin/sh

# Gradle wrapper launcher - pinned to Gradle 9.9.4.
# Regenerate with: gradle wrapper --gradle-version 9.9.4 --distribution-type bin

APP_HOME=$( cd -P "$( dirname "$0" )" >/dev/null 2>&1 && pwd )
APP_BASE_NAME=$( basename "$0" )

if [ -n "$JAVA_HOME" ] && [ -x "$JAVA_HOME/bin/java" ]; then
    JAVACMD="$JAVA_HOME/bin/java"
else
    JAVACMD=java
fi

CLASSPATH="$APP_HOME/gradle/wrapper/gradle-wrapper.jar"

if [ ! -f "$CLASSPATH" ]; then
    echo "gradle-wrapper.jar is missing. Run: gradle wrapper --gradle-version 9.9.4 --distribution-type bin" >&2
    exit 1
fi

exec "$JAVACMD" -Xmx64m -Xms64m \
    "-Dorg.gradle.appname=$APP_BASE_NAME" \
    -classpath "$CLASSPATH" \
    org.gradle.wrapper.GradleWrapperMain "$@"
