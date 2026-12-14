# MineageVipSlots

MineageVipSlots lets players with `mineagevipslots.join` join a full Spigot 1.8.8 server. It uses Bukkit permissions and creates no config or data directory.

## Install

While the server is stopped, put `MineageVipSlots.jar` in `plugins/`, then start the server. Operators receive `mineagevipslots.join` by default. Grant the same permission to any other players or ranks that should have access.

The permission only overrides Spigot's full-server login rejection. Spigot still enforces bans and whitelist restrictions. The server list continues to show Spigot's configured maximum. A proxy or host can enforce a separate limit before the login reaches Spigot.

## Build

Run `mvn package` with JDK 8 or newer. Maven produces `target/MineageVipSlots.jar`.

## License

MineageVipSlots is licensed under the [GNU General Public License version 3 only](LICENSE) (GPL-3.0-only).
