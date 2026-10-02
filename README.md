# PvPZones

**PvPZones** is a Minecraft plugin for creating dedicated PvP areas where players can fight without changing the global PvP setting of a world.

It provides zone management, player enter/leave handling, and protection against commands or claims interfering with PvP areas.

## Features

- Create dedicated PvP zones
- Zone management through commands
- Player enter/leave handling
- PvP enforcement inside zones
- Command blocking inside protected zones
- Claim-related protection
- Enter/leave effects
- Persistent zone data
- GriefPrevention compatibility
- Folia support

## Commands

The plugin provides a dedicated PvP zone command system through `PVPZoneCommand`.

Use the repository's command implementation and server help output for the current command syntax.

## Zone Behaviour

PvPZones tracks player movement through dedicated listeners and determines whether players are entering or leaving configured PvP areas.

Zones can apply special behaviour while players are inside them, including:

- PvP restrictions
- Command restrictions
- Claim interaction restrictions
- Enter/leave effects

## GriefPrevention

GriefPrevention is declared as a soft dependency.

This allows PvPZones to interact with claim-related mechanics when GriefPrevention is installed without making it a hard requirement for the plugin itself.

Integration is name-based rather than API-based: `ClaimBlockListener` checks whether the plugin is enabled, then blocks a fixed set of claim commands (`/claim`, `/trust`, `/expandclaim`, and similar) and golden-shovel block interactions while a player stands inside a PvP zone. No GriefPrevention classes are referenced, so the JAR stays free of that dependency. Claiming inside zones is controlled by the `ClaimInPVPZones` config option.

## Configuration

PvPZones provides a `config.yml` for configuring plugin behaviour.

Zone data is handled separately from the core plugin lifecycle, keeping configuration, zone management, event listeners, and scheduled tasks separated.

## Architecture

```text
me.shingas.pvpZones
├── commands
├── data
├── listeners
├── managers
├── tasks
├── utils
└── PvPZones.java
```

The project separates:

- Commands
- Persistent zone data
- Event handling
- Zone management
- Scheduled tasks
- Utility logic

## Dependencies

PvPZones has a deliberately minimal dependency footprint: **only the Paper API** is declared.

| Scope | Dependency | Version | Notes |
|---|---|---|---|
| Compile-only | `io.papermc.paper:paper-api` | `26.2.build.+` | Provided by the server; nothing is shaded or downloaded |

There are no `implementation` dependencies, no `libraries:` block in `plugin.yml`, and no Shadow plugin. The produced JAR contains only the plugin's own classes.

### Notes on undeclared libraries

- **Gson** is imported by `managers/PVPZoneManager` for zone serialization, but it is **not** declared as a direct dependency. It resolves transitively through `paper-api` and is supplied by the server at runtime. Add `compileOnly("com.google.code.gson:gson:2.14.0")` if you want the dependency to be explicit.
- **GriefPrevention** is declared `softdepend` in `plugin.yml` but is *not* a Gradle dependency, and it does not need to be. `listeners/ClaimBlockListener` detects GriefPrevention by name (`Bukkit.getPluginManager().isPluginEnabled("GriefPrevention")`) and blocks claim commands/tools by string and material matching, so the plugin compiles and runs without GriefPrevention on the classpath. The soft dependency exists purely for load ordering.

## Requirements

- Minecraft/Paper 26.2
- Java 25

No database is required. GriefPrevention is an optional soft dependency.

The plugin declares Folia support and loads `POSTWORLD`.

## Building

```bash
./gradlew build
```

On Windows:

```bat
gradlew.bat build
```

The resulting plugin JAR will be generated in:

```text
build/libs/
```

## Installation

1. Place `PvPZones.jar` into the server's `plugins` directory.
2. Optionally install GriefPrevention.
3. Start the server.
4. Configure `config.yml`.
5. Create and manage your PvP zones using the plugin's command system.

## License

Check the repository for the applicable license.
