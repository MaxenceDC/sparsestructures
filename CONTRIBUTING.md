# Working on Sparse Structures

Every supported Minecraft version is built from this single branch, with [Stonecutter](https://stonecutter.kikugie.dev/).

```
versions/<minecraft version>.properties   what depends on the Minecraft version: loaders, dependencies...
gradle.properties                         what doesn't: mod version, description...
common/src                                code shared by every loader
fabric/src, forge/src, neoforge/src       code specific to a loader
```

There is one Gradle project for each loader and Minecraft version, named `:<loader>:<minecraft version>`.

## Commands

| Command                                        | What it does                                                        |
|------------------------------------------------|---------------------------------------------------------------------|
| `./gradlew build`                              | Builds everything, the jars end up in `build/libs/<mod version>`    |
| `./gradlew :fabric:1.21.1:build`               | Builds a single loader and Minecraft version                        |
| `./gradlew :neoforge:26.4.1:runClient`         | Starts the game, its files are in `neoforge/versions/26.4.1/runs`   |
| `./gradlew "Set active project to 1.21.1"`     | Switches the version shown in the IDE                               |
| `./gradlew "Reset active project"`             | Switches back to the main version, **to do before committing**      |

## Writing code for several Minecraft versions

Just write the code as usual: most of it compiles on every version as is. When something differs between versions, use a
condition. The code for the other versions is commented out, and Stonecutter (un)comments it when needed:

```java
//? if >=1.21.9 {
return !FMLLoader.getCurrent().isProduction();
//?} else
//return !FMLLoader.isProduction();
```

It also works in `.toml` files, with `#?` instead of `//?`. For a method or class that was simply renamed, add a
replacement in `stonecutter.gradle` instead.

Then run `./gradlew build` to check that it compiles everywhere. To edit the code of another version with the help of the
IDE, make it the active one.

Forge only exists for 1.20.1 and 1.21.1, so "Reset active project" leaves `forge/src` as it was for the last of these two
that was active. Git may show a change there, but both states are equivalent: the builds are the same.

## Adding a Minecraft version

1. Copy the latest `versions/*.properties` file to `versions/<new version>.properties`, and update its content.
2. If it becomes the main version, change `main_minecraft_version` in `gradle.properties`, then run
   `./gradlew "Reset active project"`.
3. Run `./gradlew build`, and add conditions where it doesn't compile.

To drop a version, delete its file.
