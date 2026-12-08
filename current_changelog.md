# Version 1.4 | Minecraft 26.4
- Now requires [DillonLib](https://modrinth.com/mod/dillon-lib) version 1.3 or higher.
- Due to DillonLib changes, removed the menu button option.

## Server-Config Modification through Client
- Mod now uses [YACL](https://modrinth.com/mod/yacl) (YetAnotherConfigLib) again, this time with more server configurability.
- Administrators can now modify the mod's server settings via the Survival Fly configuration screen.
    - If the player is in a singleplayer world, any setting modified in the screen will change the player's local config (they do not need admin permissions in their world for this).
    - If a player is on a server, any setting modified will modify that server's config, if the player has administrator permissions (if they don't have permission, the option will be grayed out and they will be unable to change the options).

## Other Changes
- Client-config now only registers on the client.
- Renamed the Flight Speed Modification option to Allow Players to Change Flight Speed.
- Added a keybind to open the mod's main menu (Tab + S).
- Flight debug entry is now simplified.
- Removed the Toggle Flight keybind.
- Removed flight speed node.
- If allow flight speed modification reset to default.

## Issues Fixed
- Fixed issue where some events are not registered on fabric.
- Fixed issue where resetting flight speed does not display correct text.
- Fixed issue where changing flight speed in spectator mode is not allowed on servers that don't have the mod installed.