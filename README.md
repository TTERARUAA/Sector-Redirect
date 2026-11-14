# SectorSupplyRedirect for Mindustry

[![Release](https://img.shields.io/badge/release-v1.0.1-blue)](https://github.com/andrewmaiorov2010-source/Mindustry-SectorSupplyRedirect/releases/tag/v1.0.1) ![Mindustry](https://img.shields.io/badge/Mindustry-160.7-orange) ![Java](https://img.shields.io/badge/Java-17-blue)

[Русская версия](docs/README.ru.md) · [Releases](https://github.com/andrewmaiorov2010-source/Mindustry-SectorSupplyRedirect/releases) · [Report a problem](https://github.com/andrewmaiorov2010-source/Mindustry-SectorSupplyRedirect/issues)

A lightweight client-side Mindustry mod that redirects known active sector exports to your current campaign sector. It changes sector destinations, not production or the individual launch pads.

## Features

- Redirect eligible exports with one click in your campaign.
- Compact draggable HUD button with a saved position.
- A small status indicator, refreshed automatically.
- The button is hidden when connected to another player's server and restored on returning to your campaign.

## Indicator

| Colour | Meaning |
| --- | --- |
| 🔴 Red | No eligible active source is directed here, including when none are known. |
| 🟡 Yellow | Some, but not all, eligible active sources are directed here. |
| 🟢 Green | All eligible active sources are directed here and at least one exists. |

The indicator describes known export statistics and destination settings, not physical arrival of items.

## Install

1. Open [Releases](https://github.com/andrewmaiorov2010-source/Mindustry-SectorSupplyRedirect/releases) and download the JAR for the version you want.
2. Start Mindustry and open **Mods**.
3. Choose **Import mod** → **Import file**, select the JAR, and restart the game.

## Use

Enter your own campaign sector with a base. Click the floating arrow once to redirect eligible exports; drag it to move it. The position is saved. Hover over the button for the current status.

## Compatibility and limits

- Target: Mindustry Steam 160.7, Foo’s Client `caab524`, Java 17 bytecode.
- The author manually checked single-player campaign, connecting to another player’s server, and return to campaign without restarting. Compilation was checked against the official 160.7 JAR and Foo’s Client `caab524`. No general multiplayer compatibility guarantee is made.
- Only captured, same-planet sectors with a base and `anyExports()` true are counted. Its saved mean threshold is 0.01 items/second; rates can be stale. Idle launch pads with zero or unknown exports are not detected or redirected.
- No individual pads or item quantities are modified. `Sector.info.destination`, `Sector.saveInfo()` and import-cache refreshes use the game's API.
- The mod hides the UI and disallows redirects for remote clients. A local host may use it only in a supported campaign state. `hidden: true` excludes the mod from the standard mod compatibility list; it is not a guarantee for every server.

## Versions

- **v1.0.1:** restores the button after returning from a remote server; checks HUD attachment and repeats the check after about three seconds.
- **v1.0.0:** initial release; known post-multiplayer visibility issue.

The original published v1.0.1 JAR retains internal mod metadata version `1.0.0`; identify it by its release tag and `SectorSupplyRedirect-fixed.jar` filename.

## Build from source

Install JDK 17+ and place the official [Mindustry v160.7 `Mindustry.jar`](https://github.com/Anuken/Mindustry/releases/tag/v160.7) at `libs/Mindustry-v160.7.jar`, then:

```sh
./gradlew jar
```

On Windows use `gradlew.bat jar`. Alternatively pass `-PmindustryJar=/absolute/path/to/Mindustry.jar`. Output: `build/libs/SectorSupplyRedirect.jar`. The game JAR is a compile-only dependency and is not bundled. The wrapper may download Gradle 9.2.0 on first use.

## License and credits

No license has been specified for this project's code. Please ask the owner before using or redistributing it. Mindustry is distributed under GPL-3.0; the included Gradle Wrapper is part of Gradle, distributed under Apache-2.0. Consult the upstream projects for their terms. Built with assistance from OpenAI Codex.

[Source](https://github.com/andrewmaiorov2010-source/Mindustry-SectorSupplyRedirect/tree/main) · [Issues](https://github.com/andrewmaiorov2010-source/Mindustry-SectorSupplyRedirect/issues) · [Releases](https://github.com/andrewmaiorov2010-source/Mindustry-SectorSupplyRedirect/releases)
