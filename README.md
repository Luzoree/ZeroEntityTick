# ZeroEntityTick

A deliberately aggressive performance mod for **Minecraft Java 1.20.1 + Fabric**. The defaults prioritize reducing visual and mob workload over normal gameplay.

## Default max-FPS preset

| Setting | Default | Effect |
|---|---:|---|
| `disableMobAI` | `true` | Cancels the `MobEntity` AI/goal update routine. |
| `freezeMobTicks` | `true` | Cancels `MobEntity.tick()`; mobs stop moving/updating and remain loaded. |
| `hideNonPlayerEntities` | `true` | Skips rendering non-player entities, including mobs, dropped items, projectiles and XP orbs. Player models are preserved. |
| `disableParticles` | `true` | Cancels particle submissions through the client world renderer. |
| `disableWeather` | `true` | Hides client rain/thunder visuals and rain splashes. In singleplayer or on a server that has this mod installed, also keeps server weather clear. |

## Important limitations

- This does **not** remove entities from the world or stop the server from storing/iterating every entity. It suppresses the mob tick method and client rendering work. It cannot guarantee that every third-party mod's custom entity renderer or particle path uses the same hooks.
- Frozen mobs do not naturally move, attack, age, despawn, or update normally. This may break mob farms, NPCs, pets, pathfinding-dependent mechanics, and other gameplay. Turn `freezeMobTicks` off if the world behaves incorrectly.
- In multiplayer, a client-only installation can hide weather locally, but cannot change weather mechanics on the remote server. The server-weather hook only applies when the mod is installed on that server (including an integrated singleplayer server).
- Hiding entities also hides dropped items, arrows, item frames, boats, minecarts and XP orbs if they are rendered through the standard entity dispatcher. They still exist and may still be collidable or interactable.
- This mod intentionally does not promise a fixed FPS increase. The result depends on the device, world, render distance, other mods, and whether entities/particles/weather were actually a bottleneck.

## Configuration

Launch the game once with the mod installed. It creates:

`config/zeroentitytick.properties`

Change values to `true` or `false`, save the file, and fully restart Minecraft. No Cloth Config, Mod Menu, Fabric API, or other runtime mod dependency is required.

## Build

Requirements: JDK 17 and Gradle 8.6. Run:

```bash
gradle build
```

The compiled mod will be in `build/libs/`.

## Target versions

- Minecraft: 1.20.1
- Yarn: 1.20.1+build.10
- Fabric Loader: 0.15.11
- Java: 17
- Fabric Loom: 1.6.12

This source project should be compiled and tested in the target Minecraft/Pojav setup before being treated as a release build.
