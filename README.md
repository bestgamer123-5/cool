# Handsome Client

Handsome Client is a polished, dark purple and black Legacy Fabric client skeleton for Minecraft 1.8.9. It is built around a clean module manager, settings model, config persistence, HUD state, and a panel-style ClickGUI data model so features can be expanded safely.

> Theme: deep purple `#8B00FF` / bright purple `#9F00FF`, black `#0A0A0A`, sleek panels, neon accents, and light high-contrast text.

## Features

### Core
- Legacy Fabric 1.8.9 Gradle project
- Mod ID: `handsomeclient`
- Main client entrypoint: `com.handsome.client.HandsomeClient`
- Custom event bus, module manager, JSON-like config persistence, theme utilities, and mixin hook
- Profiles: PVP, Skywars, Bedwars

### Modules Included
- **Combat:** KillAura, AutoBlock, Criticals, Reach, Velocity, AutoSoup, AutoPot, AimAssist, Hitbox Visuals
- **Movement:** Sprint, Fly, Speed, NoSlow, LongJump
- **Render/HUD:** Custom Crosshair, ArmorHUD, PotionHUD, Keystrokes, Reach Display, Coordinates, FPS Display, Ping Display, Fullbright, NoHurtCam, ItemESP, PlayerESP, Nametags, TNT Timer, Damage Indicators, Hit Particles
- **Player:** AutoGG, ToggleSneak, ToggleSprint, FastPlace, FastUse, NoFall
- **World:** X-Ray, ChestESP, Radar, Minimap, Freelook, Time Changer, Weather Changer
- **Client:** Watermark, ClickGUI, HUD Editor, Profiles, Discord RPC, Cape System, Performance Lite

## Screenshots

Place screenshots in `docs/screenshots/` as implementation continues:

- `docs/screenshots/main-menu.png` — purple/black custom title screen
- `docs/screenshots/clickgui.png` — panel ClickGUI
- `docs/screenshots/hud-editor.png` — HUD editor layout

## Build

```bash
./gradlew build
```

The compiled jar will be written to `build/libs/`.

## Run Client From Gradle

```bash
./gradlew runClient
```

## Development Notes

This first implementation prioritizes a complete, organized Legacy Fabric project and a scalable architecture. Many gameplay modules are represented as toggleable modules with settings and descriptions; mixin-backed behavior can be progressively added per module. Keep anti-cheat-friendly defaults enabled and reserve blatant modes for private/testing worlds.
