# Bouncing Steve

**Beat-synchronized squash-and-stretch animation for Minecraft entities.**

[한국어 안내](README_KO.md)

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-3C8527?style=flat-square)
![Fabric](https://img.shields.io/badge/Loader-Fabric-DBD0B4?style=flat-square)
![Java](https://img.shields.io/badge/Java-21-E76F00?style=flat-square)
![Environment](https://img.shields.io/badge/Environment-Client--side-5C6BC0?style=flat-square)
![License](https://img.shields.io/badge/License-GPL--3.0--only-blue?style=flat-square)

Bouncing Steve is a client-side Fabric mod that makes third-person players,
many mobs, and other supported living entities squash, stretch, and hop
together on a shared beat.

The mod does not play music or detect audio. Play a track externally, adjust
the BPM with the in-game keys, and press `B` on a downbeat to synchronize the
animation.

## Features

- One shared beat clock for every affected entity
- Smooth full-beat squash, stretch, and hop animation
- Manual beat resynchronization
- BPM adjustment from `30` to `300` in one-BPM steps
- Toggleable client-side effect
- Render-only transforms with no hitbox, movement, combat, or server changes
- No server installation required

## Requirements

| Component | Version |
|---|---:|
| Minecraft: Java Edition | `1.21.1` |
| Java | `21` or newer |
| Fabric Loader | `0.19.3` or newer |
| Fabric API | `0.116.14+1.21.1` |

Minecraft Bedrock Edition, mobile editions, and console editions are not
supported.

## Controls

| Default key | Action |
|---|---|
| `B` | Resynchronize the current moment as the beat/contact point |
| `V` | Toggle the effect |
| `[` | Decrease BPM by 1 |
| `]` | Increase BPM by 1 |
| `F5` | Switch to third person to view your own player model |

The default BPM is `130`. Key bindings can be changed under:

```text
Options > Controls > Key Binds > Bouncing Steve
```

There are no slash commands. BPM and toggle state are not saved between game
sessions.

### Synchronizing with music

1. Start a song or video in an external player.
2. Press `B` on a strong downbeat.
3. Watch several beats for drift.
4. Press `[` if the animation is faster than the music.
5. Press `]` if the animation is slower than the music.
6. Press `B` again on a downbeat after adjusting the BPM.

## Installation

This repository currently provides the source project. To build and install
the mod:

1. Install Java 21.
2. Build the project using the instructions below.
3. Install Fabric Loader for Minecraft `1.21.1`.
4. Download Fabric API `0.116.14+1.21.1`.
5. Put Fabric API and `bouncing-steve-1.0.0.jar` in the Minecraft `mods`
   directory.
6. Launch the Fabric `1.21.1` profile.

The default Windows mods directory is:

```text
%APPDATA%\.minecraft\mods
```

Do not install the file ending in `-sources.jar`; it is intended for
development tools.

## Building from source

A separate Gradle installation is not required because the Gradle Wrapper is
included.

### Windows

```powershell
git clone https://github.com/LuaBerry/bouncing_steve.git
cd bouncing_steve
.\gradlew.bat clean build
```

### macOS or Linux

```bash
git clone https://github.com/LuaBerry/bouncing_steve.git
cd bouncing_steve
chmod +x gradlew
./gradlew clean build
```

The installable JAR is generated at:

```text
build/libs/bouncing-steve-1.0.0.jar
```

To start a development client:

```powershell
.\gradlew.bat runClient
```

On macOS or Linux, use `./gradlew runClient`.

## How it works

The animation uses one shared monotonic clock. The current beat phase is
converted with:

```text
openProgress = sin²(π × phase)
```

At the beat/contact point, an entity is at maximum squash and width. At the
middle of the beat, it reaches maximum stretch and lift.

The current source-level values are:

| Value | Range |
|---|---:|
| Vertical scale | `0.62` to `1.13` |
| Horizontal scale | `1.75` to `0.94` |
| Maximum render lift | `0.10` blocks |

These values can be changed in
`src/client/java/dev/lua/bouncingsteve/BounceAnimation.java`.

## Scope and limitations

The transform is injected into Minecraft's `LivingEntityRenderer` path. This
covers third-person player models, many mobs, armor stands, and attached
render layers.

The following are not affected:

- First-person hands and held items
- Dropped item entities
- Boats and minecarts
- Projectiles
- Blocks and block entities
- Particles

The effect is visible only on clients with the mod installed. Other players
do not need the mod unless they also want to see the animation.

## Project structure

```text
src/client/java/dev/lua/bouncingsteve/
├── BouncingSteveClient.java
├── BounceController.java
├── BounceAnimation.java
└── mixin/client/
    └── LivingEntityRendererMixin.java
```

- `BouncingSteveClient` registers key bindings and handles input.
- `BounceController` maintains the shared BPM clock.
- `BounceAnimation` converts beat phase into scale and lift.
- `LivingEntityRendererMixin` applies the render transform.

## Inspiration and attribution

This project is inspired by the **Bouncing Yaris** meme and by
[this Need for Speed adaptation](https://www.youtube.com/watch?v=MzS1v115Wa4).
It does not redistribute the original video, music, game assets, or vehicle
assets.

Bouncing Steve is an independent fan project. It is not affiliated with or
endorsed by the creators of the referenced works, Toyota, Electronic Arts,
Mojang Studios, Microsoft, or the Fabric project.

## Contributing

Bug reports, feature suggestions, and pull requests are welcome. Before
submitting a change, run:

```powershell
.\gradlew.bat clean build
```

## License

Copyright (C) 2026 Lua.

This project is licensed under the
[GNU General Public License v3.0 only](LICENSE), identified by the SPDX
expression `GPL-3.0-only`.

The bundled Gradle Wrapper component retains its upstream license notices.
