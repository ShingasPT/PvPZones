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

## Requirements

- Minecraft/Paper 26.2
- Java

GriefPrevention is an optional soft dependency.

The plugin declares Folia support.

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
