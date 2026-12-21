# Agent notes

Non-obvious traps only. README.md already has the mod idea, versions, `./gradlew build`, and `./gradlew runClient`. Eating rotten flesh should make the player fart; that behavior is not implemented. Do not expand on how to implement it unless asked.

## Toolchain

- `minecraft_version` and `neo_version` in `gradle.properties` must agree or the artifact is invalid. Do not copy their values. `minecraft_version_range` also lives there.
- The Java toolchain language version is set in `build.gradle`. `settings.gradle` applies the Foojay toolchain resolver so Gradle can provision that JDK. Do not name that JDK major version. Do not target Java 17 or 21. This is not a 1.20 or 1.21 mod.
- `org.gradle.configuration-cache=true`. Daemon heap is `org.gradle.jvmargs=-Xmx1G`.

## Identity and metadata

- Entrypoint `src/main/java/network/schabel/gasmod/GasMod.java`: `@Mod(GasMod.MOD_ID)`, `MOD_ID = "gasmod"`. `gradle.properties` says `mod_id` must match that constant. Package matches `mod_group_id` (`network.schabel.gasmod`).
- `archivesName = mod_id`, so the jar is `build/libs/gasmod-<mod_version>.jar`. Gradle root project name is `minecraft-gas-mod`. Do not name the jar from the directory.
- Metadata template is `src/main/templates/META-INF/neoforge.mods.toml`. There is no `src/main/resources`. Task `generateModMetadata` expands `${minecraft_version}`, `${minecraft_version_range}`, `${neo_version}`, `${mod_id}`, `${mod_name}`, `${mod_license}`, and `${mod_version}` into `build/generated/sources/modMetadata`. A missing property fails the build. Never edit `build/`, including `build/generated/sources/modMetadata` and `build/resources/main/META-INF/neoforge.mods.toml`.

## Runs

Task names from `./gradlew tasks --all`: `runClient`, `runServer`, `runData`, `runGameTestServer`.

- `./gradlew runServer` adds program arg `--nogui`.
- `./gradlew runData` args: `--mod gasmod --all --output` the absolute path of `src/generated/resources`, `--existing` the absolute path of `src/main/resources` (that directory is not in the tree).
- `./gradlew runGameTestServer` launches GameTestServer, runs registered gametests, then exits. `build.gradle` says it crashes by default when no gametests are provided. Do not use it as a compile check.
- `client`, `server`, and `gameTestServer` set `neoforge.enabledGameTestNamespaces` to `gasmod` only. `data` does not. The runs comment says gametests are also available under `/test` on the other run configs.

## Generated output

- `sourceSets.main.resources` includes `src/generated/resources`. That directory is not in the tree until datagen. Cache `**/src/generated/**/.cache/` is gitignored. `.gitattributes` forces LF on `src/generated/**/*.json` and the cache files.
- Gitignored: `run/` (client/server working directory), `build/`, `.gradle`, `repo/` (local maven publish target in `build.gradle`).

## Not set up

- No `src/test`, no JUnit, no `testImplementation`. `./gradlew test` exists and is not the behavior check.
- Mixins and access transformers are commented out in `build.gradle` and the mods.toml template. Do not assume they are wired.
- JEI, flat-dir, and sister-project dependency examples in `build.gradle` are MDK comments. Do not implement them.
- `TEMPLATE_LICENSE.txt` is MIT and covers NeoForged MDK template files only. The mod license is GPL-3.0 (`LICENSE`, `mod_license`). Do not relicense.
