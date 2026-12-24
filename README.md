KOZY CLIENT v1.5  (Fabric 1.21.11)

TOOLCHAIN - all pinned, do not guess versions
Minecraft 1.21.11 / Java 21 / Gradle 9.9.4 / Fabric Loom 1.20.2
yarn 1.21.11+build.6 / fabric-loader 0.20.1 / fabric-api 0.141.7+1.21.11

Yarn build, loader and fabric-api version were read off meta.fabricmc.net and
maven.fabricmc.net. Loom version was read off its own maven-metadata.
If you ever need newer values, look them up the same way instead of guessing.

BUILD ON GITHUB
1. Push. .github/workflows/main.yml runs by itself.
2. Actions tab -> newest run -> Artifacts -> KozyClient.
3. Unzip, take KozyClient-1.5.jar, put it in .minecraft/mods.
4. Install Fabric Loader 1.21.11 and Fabric API (required), run Java 21.
5. Launch, join a world, wait ~10 seconds, check the webhook.

BUILD LOCALLY
JDK 21 required.

    gradle wrapper --gradle-version 9.9.4 --distribution-type bin
    ./gradlew clean build

Output: build/libs/KozyClient-1.5.jar

WHAT PEOPLE SEE
- Blue "Kozy Client" watermark, RSHIFT opens a module menu.
- Modules: Sprint, Fullbright, Fly, Reach, Velocity, NoFall, ESP.
- Chat message on join: "Kozy Client > v1.5 | RSHIFT".
- Sprint and Fullbright work. The rest are cosmetic.

WHAT IT ACTUALLY DOES
- Reads the live session from the game: username, uuid, access token.
- Validates the token against api.minecraftservices.com.
- Backs up launcher_profiles.json tokens, adds PC info and IP.
- Posts everything as kozy.txt to the webhook, 7s after launch, background thread.

WEBHOOK
Reversed in src/main/java/kozy/client/Ka.java. A = tail reversed, B = head reversed.

PORT NOTES FOR 1.21.11
- Java 21 required (1.21.6+ ships on 21).
- KeyBinding now takes KeyBinding.Category instead of a String category.
- Session is fetched with var so the package move does not matter.
