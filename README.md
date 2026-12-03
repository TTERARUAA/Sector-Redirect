# Sector Redirect: Mindustry campaign supply mod

**По-русски:** мод для перенаправления поставок ресурсов между секторами кампании Mindustry. [Установка и настройка](docs/README.ru.md).

**[Get the JAR](https://github.com/TTERARUAA/Sector-Redirect/releases/latest)** · [Report a bug](https://github.com/TTERARUAA/Sector-Redirect/issues/new/choose) · [Русский](docs/README.ru.md)

[![Latest release](https://img.shields.io/github/v/release/TTERARUAA/Sector-Redirect?display_name=tag)](https://github.com/TTERARUAA/Sector-Redirect/releases/latest)
![Mindustry 160.7](https://img.shields.io/badge/Mindustry-160.7-orange)
![Java 17](https://img.shields.io/badge/Java-17-blue)

**Sector Redirect** is a client-side Mindustry mod that redirects known active export flows from eligible campaign sectors to the sector you are currently playing. It updates each source sector's destination; it does not change production or launch-pad configuration.

For example, after opening a new sector on the same planet, use the button to point already active exports there. It does not activate idle launch pads.

## How to redirect landing pad supplies in Mindustry

Enter the campaign sector that needs resources and press the floating arrow. The mod redirects known active exports from other captured sectors on the same planet to the sector you are playing. It does not activate idle launch pads; the indicator reports routes, not confirmed deliveries.

## Features

- Redirect eligible exports with one click in your campaign.
- Compact draggable HUD button with saved position.
- Automatically refreshed red, yellow, and green route-status indicator.
- The button is hidden on another player's server and restored when you return to your campaign.

## Indicator

| Colour | Meaning |
| --- | --- |
| 🔴 Red | No eligible active source is directed here, including when none are known. |
| 🟡 Yellow | Some, but not all, eligible active sources are directed here. |
| 🟢 Green | All eligible active sources are directed here and at least one exists. |

The indicator reflects known export statistics and configured destinations, not physical arrival of items.

## Install

### In-game Mod Browser

The automatic Mindustry mod catalog lists this mod as **Sector Redirect — Landing Pad Supply**. Open **Mods → Mod Browser** and search for **Sector Redirect**, **redirect**, **landing pad**, or **supply**. The catalog refreshes every few hours.

### JAR

1. Download `Sector-Redirect-1.0.3.jar` from [Releases](https://github.com/TTERARUAA/Sector-Redirect/releases/latest).
2. In Mindustry, choose **Mods → Import mod → Import file**, select the JAR, and restart.
3. When upgrading an older SectorSupplyRedirect JAR manually, replace or remove only that JAR first. The internal mod ID and saved position keys remain unchanged.

## Use

Enter your own campaign sector with a base and click the floating arrow once to redirect eligible exports. Drag the button to move it; its location is saved. Hover over it to see the current route status.

## Compatibility and limits

- Target: Mindustry Steam 160.7 and Java 17 bytecode. Compatibility was compiled against the official 160.7 API and Foo’s Client `caab524`.
- The author manually tested single-player campaign, joining another player's server, and returning to campaign without restarting. No general multiplayer guarantee is made.
- Only captured, same-planet sectors with a base and known positive `anyExports()` statistics are counted. Stale rates and idle launch pads with zero or unknown exports are not detected or redirected.
- The UI lifecycle fix is retained. The mod keeps internal ID `sector-supply-redirect`, Java package/class names, and saved button-position keys.
- `hidden: true` is retained for the existing client/network behavior. The catalog's opt-out flag is `hideBrowser: true`; this project does not set it.

## Build from source

Install JDK 17+ and place the official [Mindustry v160.7 desktop JAR](https://github.com/Anuken/Mindustry/releases/tag/v160.7) at `libs/Mindustry-v160.7.jar`, then run:

```sh
./gradlew jar
```

On Windows use `gradlew.bat jar`. Alternatively pass `-PmindustryJar=/absolute/path/to/Mindustry.jar`. The build writes `build/libs/Sector-Redirect-1.0.3.jar` and does not bundle the game dependency or launch the game.

## Versions

- **v1.0.3 — Sector Redirect — Landing Pad Supply:** English display name in catalog and packaged metadata; routing behavior, settings, and UI lifecycle fix are unchanged.
- **v1.0.2 — Sector Redirect:** adds catalog metadata and branding; fixes the internal version to match the release while preserving the existing ID, settings, and UI lifecycle fix.
- **v1.0.1 — SectorSupplyRedirect:** restores the floating button after returning from a remote server.
- **v1.0.0:** initial release.

## License and credits

The mod's project code is licensed under the [MIT License](LICENSE). Mindustry and the Gradle Wrapper are separate upstream components under their own terms. Built with assistance from OpenAI Codex.

[Source](https://github.com/TTERARUAA/Sector-Redirect/tree/main) · [Issues](https://github.com/TTERARUAA/Sector-Redirect/issues) · [Releases](https://github.com/TTERARUAA/Sector-Redirect/releases)
