# Ez visual

A starter Fabric client mod for Minecraft 1.21.11, focused on cosmetic UI and HUD.

## Features
- Open ClickGUI with **Right Shift**.
- Visual Only Mode is enabled by default.
- Cosmetic watermark HUD.
- Toggleable cosmetic/interface options.
- Fail-closed registry rule: gameplay-category entries cannot be enabled while Visual Only Mode is on.

## Intentionally not included
This starter project does not implement KillAura, AutoClicker, AimAssist, player ESP, tracers, or other gameplay automation / player-tracking cheats. Visual Only Mode is therefore a genuine cosmetic-only configuration rather than a switch that merely hides cheat controls.

## Build
- Install JDK 21.
- Open this folder in IntelliJ IDEA or import it as a Gradle project.
- Run `gradle build` (or use the Gradle wrapper if you add one).
- The mod JAR will be in `build/libs/`.

Dependency versions are declared in `gradle.properties`. If Fabric publishes a newer compatible patch for 1.21.11, update the Fabric Loader, Yarn mappings, Fabric API, and Loom versions together.
