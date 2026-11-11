# GumdoJourney Video Publisher (GVIP)

A Java application to publish videos to my _GumdoJourney_ YouTube channel.

## Table of Contents

- [Getting Started](docs/getting-started.md)
- [Architecture](docs/architecture.md)

## Standalone packaging

This project can be packaged as a single executable JAR for running outside VS Code.

1. Build the shaded jar:
   `mvn clean package`
2. The artifact is created at `target/gvip-0.1.0-SNAPSHOT-all.jar`.
3. Keep an editable config file outside the jar, for example:
   `config/gvip.properties`
4. Run it with an explicit config path if needed:
   `java -Dgvip.config="C:/path/to/gvip.properties" -jar target/gvip-0.1.0-SNAPSHOT-all.jar`

The app will also look for `config/gvip.properties` or `gvip.properties` in the working directory automatically.
