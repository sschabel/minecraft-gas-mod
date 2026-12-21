# Gas Mod

A learning NeoForge mod. Eating rotten flesh will make the player fart. That behavior is not implemented yet.

- Mod id: `gasmod`
- Display name: Gas Mod
- Package: `network.schabel.gasmod`
- Minecraft: 26.4.1
- NeoForge: 26.4.1.3-beta
- Java: 25
- License: GPL-3.0 (`LICENSE`)
- Version: 0.1.0 (`mod_version` in `gradle.properties`)

NeoForge is the loader that starts Minecraft and then loads mods. Vanilla Minecraft has no loader. Dropping this mod's jar into a vanilla instance does not load it.

There are three ways to run it: the development client (including singleplayer), a development dedicated server, or a normal client and dedicated server installed separately. Use the headings below. Do not start the two development tasks at the same time.

## Prerequisites

You need this project on disk and a terminal. Run every command from the project root: the folder that contains `gradlew`, `gradlew.bat`, and `settings.gradle`.

You do not install Gradle. The wrapper is already in the repo.

On Linux and macOS the command is `./gradlew`. On Windows, in Command Prompt or PowerShell, it is `gradlew.bat` with the same arguments. Examples below use `./gradlew`.

Minecraft 26.4.1 ships Java 25, and this project targets that. You need a JDK 25 available, or a network connection so Gradle can download one. `settings.gradle` applies `org.gradle.toolchains.foojay-resolver-convention` 1.0.0, which is what lets Gradle provision that JDK. You do not pick a different Java version for the Gradle tasks.

The first build or run downloads and decompiles Minecraft. That can take about 10 minutes. Later runs are faster. That is normal.

A normal launcher install, further down, also needs Minecraft Java Edition and the NeoForge installer. `./gradlew runClient` and `./gradlew runServer` do not.

## Build

```sh
./gradlew build
```

This writes `build/libs/gasmod-0.1.0.jar`. The version in that name is `mod_version` from `gradle.properties`.

Keep that jar for a launcher or dedicated-server install. The development tasks do not use it. They load the mod from the project source. Do not copy the jar into `run/mods` for those tasks. That can load the mod twice.

## Run the client

This is the normal way to play, including singleplayer.

```sh
./gradlew runClient
```

A Minecraft window opens. This development client does not sign in to a Microsoft account. DevLogin is not enabled, so you get a development player. Use the main menu. There is no login step to complete.

Singleplayer starts an integrated server inside the client. The game window and the world are one process, so the mod is on both the client and the server. You do not also start `./gradlew runServer`.

Worlds, options, and config for this task go in `run/`, which is gitignored. `runServer` uses that same folder. Starting both at once makes them share worlds, config, and the lock Minecraft puts on a world so two servers cannot open it. Run one, stop it, then start the other.

Close the game window when you are done.

How you know it loaded: the Gradle output contains `Gas Mod initializing`, and the main menu has a Mods button that lists the mod as Gas Mod.

## Run the dedicated server

A dedicated server hosts a world and has no game window. This is not how you play singleplayer.

```sh
./gradlew runServer
```

The task already passes `--nogui`, so the terminal is the only console. It loads the mod from source, and it uses the same `run/` folder as `runClient`. Do not start it while `runClient` is running, and do not copy the jar into `run/mods`.

The first launch writes `run/eula.txt` and exits. Open that file. Read [Mojang's EULA](https://www.minecraft.net/en-us/eula). Only if you agree, change `eula=false` to `eula=true`, save, and run `./gradlew runServer` again. Do not change that line if you do not agree.

Stop the server by typing `stop` in that console and pressing Enter.

How you know it loaded: the output contains `Gas Mod initializing`. There is no Mods button, because there is no game window. After you accept the EULA, the process stays up until you type `stop`.

## Install the jar in a normal client

This is not `./gradlew runClient`. The development client runs from this project and loads source. A normal client is a NeoForge profile in the Minecraft launcher. That profile cannot see this project's source. It only loads jars in its own `mods` folder.

1. Build the jar.
2. Download the NeoForge `26.4.1.3-beta` installer for Minecraft `26.4.1` from the NeoForge project site: <https://projects.neoforged.net/neoforged/neoforge>
3. Close the Minecraft launcher and run that installer. If it does not open on its own, run `java -jar` on the installer file. `java -version` should report version 25. The JDK that Gradle downloads for `./gradlew` is only for those tasks. It is not automatically the `java` on your PATH.
4. In the installer, leave **Install client** selected and click **Proceed**. That adds NeoForge `26.4.1.3-beta` to the launcher. The profile it creates uses the standard `.minecraft` folder as its game directory.
5. In the launcher, open the **Installations** tab and click **New Installation**. Name it. Select NeoForge `26.4.1.3-beta`. Set the game directory to a folder outside `.minecraft` (`%APPDATA%\.minecraft` on Windows, `~/Library/Application Support/minecraft` on macOS, `~/.minecraft` on Linux). Press **Install**.
6. Launch that installation once. NeoForge creates a `mods` folder in the game directory you chose.
7. Copy `build/libs/gasmod-0.1.0.jar` into that `mods` folder.
8. Launch that installation again.

The launcher uses your normal Minecraft sign-in. That is separate from the development player used by `runClient`.

## Run on both

This means a dedicated server and a client connected to it. Use two separate installs, not two Gradle tasks at once.

1. Build the jar.
2. Install NeoForge `26.4.1.3-beta` for Minecraft `26.4.1` on the client and on the dedicated server. The installer is on <https://projects.neoforged.net/neoforged/neoforge>. The client install is the previous section.
3. For the server, pick an empty folder that is not this project's `run/` directory. In that folder, run the installer with `--installServer`. On Linux and macOS:

   ```sh
   java -jar /path/to/neoforge-installer.jar --installServer
   ```

   On Windows:

   ```bat
   java -jar C:\path\to\neoforge-installer.jar --installServer
   ```

   Use the path of the installer you downloaded. The installer creates `run.sh` and `run.bat` in that folder. Those start this installed server. They are not `./gradlew runServer`.
4. Start the installed server with `./run.sh` on Linux and macOS, or `run.bat` on Windows. The first launch writes `eula.txt` and a `mods` folder beside `run.sh` / `run.bat`, then exits. That `eula.txt` is not `run/eula.txt`.
5. Put the same `gasmod-0.1.0.jar` in that `mods` folder, beside `run.sh` / `run.bat` and `eula.txt`. The client copy is the one in the custom installation's `mods` folder from the previous section.
6. Read [Mojang's EULA](https://www.minecraft.net/en-us/eula). Only if you agree, change `eula=false` to `eula=true` in that `eula.txt`. Start the server again with `./run.sh` or `run.bat`.
7. Launch the custom installation from the previous section, not vanilla Minecraft. On the main menu, open Multiplayer, then Direct Connection. If the server is on the same computer, the address is `localhost`. The default port is 25565, so leave the port off. If the server is on another computer, use that computer's address.
8. Minecraft, NeoForge, and the mod jar must match on both sides. A vanilla client has no loader and cannot join this server.

Do not use `./gradlew runClient` as that client. It does not sign in to a Microsoft account, and a normal dedicated server expects that sign-in. Do not run it at the same time as `./gradlew runServer`.

Stop the installed server by typing `stop` in its console.

## How you know it worked

- `./gradlew build` finishes, and `build/libs/gasmod-0.1.0.jar` exists.
- A development client or development server prints `Gas Mod initializing`.
- A client, development or launcher, lists Gas Mod under the Mods button on the main menu.
- A dedicated server stays up after `eula=true`, and its log has that same line.
- Eating rotten flesh does nothing special. The fart behavior is not implemented yet.
