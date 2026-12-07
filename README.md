<h1 align=center>AutoSell</h1>

<h3 align=center>Yeah, I'll add normal README later...</h3>

## Building

Minecraft 26.3 mods target Java 25, and Loom 1.18 requires Gradle itself to run on Java 25.
Set `JAVA_HOME` to a JDK 25 installation before building:

```bash
./gradlew build
```

The build produces:

- `fabric/build/libs/autosell-fabric-26.3-<version>.jar`
- `neoforge/build/libs/autosell-neoforge-26.3-<version>.jar`
