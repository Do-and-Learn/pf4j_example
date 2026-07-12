# PF4J + MinIO PoC

This project has three modules:

- `plugin-api` defines the PF4J extension point.
- `example100` builds `example-1.0.0.jar` and returns `Hi, xxx!`.
- `example101` builds `example-1.0.1.jar` and returns `Hello, xxx!`.

The root application:

- downloads `example-1.0.0.jar` or `example-1.0.1.jar` from MinIO;
- stores it in a temporary PF4J plugins directory;
- loads the plugin with `DefaultPluginManager`;
- prints the greeting for the supplied name.

Run MinIO:

```bash
docker compose up -d
```

Build the plugin jars:

```bash
./gradlew :example100:jar :example101:jar
```

Upload them to MinIO bucket `pf4j-plugins`:

```bash
docker compose exec minio-mc sh -lc 'mc alias set local http://minio:9000 minioadmin minioadmin && mc cp /workspace/example100/build/libs/example-1.0.0.jar local/pf4j-plugins/'
docker compose exec minio-mc sh -lc 'mc alias set local http://minio:9000 minioadmin minioadmin && mc cp /workspace/example101/build/libs/example-1.0.1.jar local/pf4j-plugins/'
```

Run the app:

```bash
./gradlew run --args="--version=1.0.0 --name=Alice"
./gradlew run --args="--version=1.0.1 --name=Alice"
```
