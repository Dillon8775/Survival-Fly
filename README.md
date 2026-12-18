<img alt = "Survival Fly Logo" src="https://cdn.modrinth.com/data/cached_images/e2b9551da9335534161ce8effafb9c68e8e12630_0.webp">

<hr>

<div align="center">
    <h1>Adds a <i>/flight</i> command for survival players!</h1>
    <a href="https://fabricmc.net/" target="_blank">
        <img alt = "Available for Fabric" width = 180 src="https://raw.githubusercontent.com/Dillon8775/ImageGIFs/bea139c3e815b97073cc4c22436e384f34908583/badges/available-for-fabric.svg">
    </a>
    <a href="https://neoforged.net/" target="_blank">
        <img alt = "Available for NeoForged" width = 200 src="https://raw.githubusercontent.com/Dillon8775/ImageGIFs/bea139c3e815b97073cc4c22436e384f34908583/badges/available-for-neoforge.svg">
    </a>
    <a href="https://files.minecraftforge.net/net/minecraftforge/forge/" target="_blank">
        <img alt = "Available for Forge 1.20.1" width = 220 src="https://raw.githubusercontent.com/Dillon8775/ImageGIFs/bea139c3e815b97073cc4c22436e384f34908583/badges/available-for-forge-1-20-1.svg">
    </a>
    <br><br>
        <img alt = "Latest Version" width = 500 src="https://raw.githubusercontent.com/Dillon8775/ImageGIFs/bea139c3e815b97073cc4c22436e384f34908583/badges/minecraft-latest-version.svg">
    <br><br>
        <img alt = "Server-side, client optional" width = 400 src="https://raw.githubusercontent.com/Dillon8775/ImageGIFs/bea139c3e815b97073cc4c22436e384f34908583/badges/side-server-client-optional.svg">
    <br><br>
    <a href="https://modrinth.com/mod/dillon-lib/versions" target="_blank">
      <img alt = "Requires DillonLib" width=350 src="https://raw.githubusercontent.com/Dillon8775/ImageGIFs/bea139c3e815b97073cc4c22436e384f34908583/badges/requires-dillonlib.svg">
    </a>
    <br><br>
    <a href="https://modrinth.com/mod/balm/versions" target="_blank">
      <img alt = "Requires Balm" width="300" src="https://raw.githubusercontent.com/Dillon8775/ImageGIFs/bea139c3e815b97073cc4c22436e384f34908583/badges/requires-balm.svg">
    </a>
    <br><br>
    <a href="https://modrinth.com/mod/yacl/versions" target="_blank">
      <img alt = "Requires YetAnotherConfigLib" width=270 src="https://raw.githubusercontent.com/Dillon8775/ImageGIFs/bea139c3e815b97073cc4c22436e384f34908583/badges/requires-yacl.svg">
    </a>

<hr>

<h1>🚨 Disclaimer ⚠️</h1>
This mod is not a hack. It only works on servers that have this mod installed.
<br><br>
It's intention is to allow server owners to let survival players use flight with different settings if they choose so.
<br><br>
Attempting to use this mod on a server that <b>explicitly does not allow flying</b> can and will result in a punishment that <b>I</b> (the mod creator) will not be responsible for.
<br><br>
<i>Fly responsibly!</i>

<hr>

<h1>📃 Features 📜</h1>

<details>
    <summary>
        <h2>🪽 Fly in Survival Mode</h2>
    </summary>
    <ul>
        <li><h3>Use <i>/flight</i> to toggle flight in survival mode!</h3></li>
        <li>In newer versions, you can also press <b>CTRL + ALT + F</b> to toggle flight!</li>
        <br>
        <li><b>Command Usages:</b> <code>/flight</code>, <code>/flight <i>enable/disable 'target(s)'</i></code></li>
        <li><sub><i>Only server operators can toggle flight for others players.</i></sub></li>
        <br>
        <p>
            <img alt = "Fly in Survival Mode" width="600" src="https://github.com/Dillon8775/ImageGIFs/blob/survival-fly/gifs/fly_in_survival_mode.gif?raw=true">
        </p>
    </ul>
</details>

<details>
    <summary>
        <h2>⚡Flight Speed</h2>
    </summary>
    <ul>
        <li>Use <b>ALT + SCROLL</b> to change flight speed, and press <b>B</b> to reset your flight speed <i>(client-side installation required).</i></li>
        <br>
        <li><b>Command Usages:</b> <code>/flightspeed <i>set speed% `target(s)`</i></code>, <code>/flightspeed <i>get `target`</i></code>, <code>/flightspeed <i>reset `target(s)`</i></code></li>
        <li><sub><i>Only server operators can change the flight speed for other players.</i></sub></li>
        <br>
        <li>Use <code><i>/flightspeed allowmodification</i></code> to toggle whether all players should be able to change their flight speed.</li>
        <li>If they are a server operator, or have a LuckPerms permission node <i>(see below)</i>, this will not apply to them.</li>
        <br>
        <p>
            <img alt = "Flight Speed" width="600" src="https://github.com/Dillon8775/ImageGIFs/blob/survival-fly/gifs/flightspeed.gif?raw=true">
        </p>
    </ul>
</details>

<details>
    <summary>
        <h2>ⓘ Flight Status</h2>
    </summary>
    <ul>
        <li>Displays if the target player has flying abilities.</li>
        <br>
        <li><b>Command Usage:</b> <code>/flightstatus <i>`target`</i></code></li>
        <li><sub><i>Only server operators can view the flight status of other players.</i></sub></li>
        <br>
        <p>
            <img alt = "Flight Status" width="600" src="https://github.com/Dillon8775/ImageGIFs/blob/survival-fly/gifs/flightstatus.gif?raw=true">
        </p>
    </ul>
</details>

<details>
    <summary>
        <h2>👀 Crouch Flight</h2>
    </summary>
    <ul>
        <li>Allows the player to crouch in-place while flying.</li>
        <li>Hold <b>CTRL + SHIFT</b> to use crouch flight.</li>
        <br>
        <li><i>Anyone</i> can use this feature, if they enable it client-side in their options.</li>
        <br>
        <p>
            <img alt = "Crouch Flight" width="600" src="https://github.com/Dillon8775/ImageGIFs/blob/survival-fly/gifs/crouch_flight.gif?raw=true">
        </p>
    </ul>
</details>

<hr>

<h1>⚙️ Modes</h1>

<details>
    <summary>
        <h2>✨ Friendly Flight</h2>
    </summary>
    <ul>
        <li>Temporarily disables player flight abilities when entering combat or being attacked.</li>
        <li>For <i>each player</i> involved in combat, their flight will be disabled for <b>20 seconds.</b></li>
        <br>
        <li>You can choose if flight should be disabled from <code>player combat</code> <i>and</i> <code>mob combat</code>, or <code>player combat only</code>.</li>
        <br>
        <li>For singleplayer users, set the <code>Friendly Flight</code> option to either <code>Players and Mobs</code>, or <code>Players only</code>.</li>
        <li>For server owners, use the following command: <code>/friendlyflight <i>off/players_and_mobs/players_only</i></code>.</li>
        <br>
        <p>
            <img alt = "Friendly Flight" width="600" src="https://github.com/Dillon8775/ImageGIFs/blob/survival-fly/gifs/friendly_flight.gif?raw=true">
        </p>
    </ul>
</details>

<details>
    <summary>
        <h2>🦋 Elytra Flight</h2>
    </summary>
    <ul>
        <li>Requires players to wear an elytra to use flying abilities.</li>
        <li>Elytra durability will decrement as the player flies.</li>
        <li>The faster the player's flight speed, the more elytra durability will wear down.</li>
        <br>
        <p>
            <img alt = "Elytra Flight" width="600" src="https://github.com/Dillon8775/ImageGIFs/blob/survival-fly/gifs/elytra_flight.gif?raw=true">
        </p>
    </ul>
</details>

<details>
    <summary>
        <h2>♨️ Flight Exhaustion</h2>
    </summary>
    <ul>
        <li>Makes players lose hunger points when using flying abilities.</li>
        <li>The faster the player's flight speed, the more hunger they lose.</li>
        <br>
        <p>
            <img alt = "Flight Exhaustion" width="600" src="https://github.com/Dillon8775/ImageGIFs/blob/survival-fly/gifs/flight_exhaustion.gif?raw=true">
        </p>
    </ul>
</details>

<hr>

<h1>📖 Server Owners Manual</h1>
</div>

<details>
    <summary>
        <h2>🔒 Server-Config Modification through Client</h2>
    </summary>
    Since version 1.4, players with administrator permissions are able to modify the server's Survival Fly config through their client, just as if they were modifying their client config.
    <br><br>
    To do this, you must download <a href="https://modrinth.com/mod/yacl">YACL (YetAnotherConfigLib)</a>, and then open the Survival Fly config via the mod's main menu like normal.
    <br><br>
    Once the config screen opens, the mod will automatically then determine which config to modify (either your local client config, or the server config)
    <br><br>
    If you are the owner in a <b>Singleplayer/LAN</b> world, the mod will always attach to your client-config.
    <br>
    If you are a player on a <b>server</b> that <b>does not</b> have Survival Fly installed, the mod will attach to your client-config.
    <br><br>
    If you are a player on a <b>server</b> that <b><i>does</i></b> have Survival Fly installed...
    <ol>
        <li>If you have <b>adminstrator permissions</b> on the server, the mod will attach to the server-config, and any changes you make will apply to the server you are playing on.</li>
        <li>Otherwise, the mod will attach to your client-config.</li>
    </ol>
</details>

<details>
    <summary>
        <h2>🔑 Permissions</h2>
    </summary>
    Use <i>/permissions</i> to set the permission level in which players can use basic Survival Fly commands. These commands include...
    <ul>
        <br>
        <li>/flight</li>
        <li>/flightspeed</li>
        <li>/flightstatus</li>
    </ul>
    <h3>Permission Levels</h3>
    <ul>
        <li><b>Regular</b> <i>(default option)</i></li>
        <sub><i>Anyone can use commands.</i></sub>
        <br><br>
        <li><b>Moderator</b></li>
        <sub><i>Players that bypass spawn protection can use commands.</i></sub>
        <br><br>
        <li><b>Gamemaster</b></li>
        <sub><i>Players that have higher authority, such as permission to use command blocks, change gamemode, change difficulty, etc. can use comands.</i></sub>
        <br><br>
        <li><b>Admin</b></li>
        <sub><i>Only players with operator can use commands.</i></sub>
    </ul>
    <br>
Note: Permission level "Regular" means that players can only use Survival Fly commands on themselves. Only operators can use these commands on other players.
</details>

<details>
    <summary>
        <h2>🔗 LuckPerms Integration</h2>
    </summary>
    You can use <a href="https://modrinth.com/mod/luckperms">LuckPerms</a> with this mod!
    <br>
    <sub><i>Only available on version 1.3 or higher.</i></sub>
    <br><br>
    <h3>Permission Nodes</h3>
    <ul>
        <li><b>survivalfly.flight</b> - Allows <i>/flight</i> and <i>/flightstatus</i>.</li>
        <li><b>survivalfly.flight_speed</b> - Allows <i>/flightspeed</i>.</li>
        <li><b>survivalfly.operator</b> - Gives the player permission to use all Survival FLy commands and change server settings.</li>
    </ul>
    Note: LuckPerms is optional! Meaning, if you don't want to use LuckPerms:
    <ol>
        <li>Command permissions are based on Survival Fly's built-in "permission" system, which you can view above.</li>
        <li>With LuckPerms installed, permissions are determined by the permission nodes, listed above.</li>
    </ol>
    Due to a <a href="https://github.com/LuckPerms/LuckPerms/issues/3963">NeoForged 1.21.1 incompatibility issue w/ LuckPerms,</a> LuckPerms will not work with this version of Minecraft with NeoForged.
</details>

<hr>

It is recommended that players install this mod client-side to get the best experience on servers that allow this mod.

With that being said, <b>only use this mod on servers that have it installed.</b> I am not responsible for any punishments you may receive if you choose to view this mod as a hack.

<hr>

Created by Dillon8775. All rights reserved unless explicitly stated.