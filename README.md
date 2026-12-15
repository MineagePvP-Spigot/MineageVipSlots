# MineageVipSlots

Lets players with permission join a full Spigot server.

## Supports

* Java 8 and Spigot 1.8.8.

## Features

* Overrides Spigot's full-server login rejection for players with `mineagevipslots.join`.
* Uses Bukkit permissions. Spigot still enforces bans and whitelist restrictions, and the server list continues to show the configured maximum.
* Creates no config or data directory.

A proxy or host can enforce a separate limit before the login reaches Spigot.

## Installation

Stop the server, place `MineageVipSlots.jar` in `plugins/`, and start the server. Operators can join a full server even if a permissions plugin sets `mineagevipslots.join` to false for them. Grant the same permission to any other players or ranks that should have access.

## Building from source

Run `mvn package` with JDK 8 or newer. Maven produces `target/MineageVipSlots.jar`.

## Commands

This plugin has no commands.

## Permissions

| **Permission** | **Description** | **Default** |
| --- | --- | --- |
| `mineagevipslots.join` | Join when Spigot's login check reports that the server is full. | Operator |

## License

MineageVipSlots is licensed under the [GNU General Public License version 3 only](LICENSE) (GPL-3.0-only).
