# ZeroEntityTick

A deliberately aggressive performance mod for **Minecraft Java 1.20.1 + Fabric**. The default preset prioritizes reducing entity and visual workload over normal gameplay.

## Default max-FPS preset

| Setting | Default | Effect |
|---|---:|---|
| `disableMobTicks` | `true` | Cancels `MobEntity.tick()`. Mobs stop their normal ticking, including AI updates. |
| `hideNonPlayerEntities` | `true` | Skips rendering non-player entities through the vanilla entity dispatcher. Player models remain visible. |
| `disableParticles` | `true` | Cancels standard particle submissions through `ParticleManager.addParticle`. |
| `disableWeatherVisuals` | `true` | Cancels the vanilla world weather rendering pass (rain/snow visuals). |

## Important limitations

- This does **not** remove entities from the world or stop the server from storing/iterating every entity. It cancels the normal tick method for `MobEntity` instances and skips their standard rendering path.
- Frozen mobs do not naturally move, attack, age, despawn, or update normally. This may break mob farms, NPCs, pets, pathfinding-dependent mechanics, and other gameplay.
- In multiplayer, mob ticking is affected only where the mod is installed. The client-side visual options affect the local client.
- Hiding non-player entities also hides dropped items, arrows, item frames, boats, minecarts and XP orbs if they use the vanilla entity dispatcher. They still exist and may remain collidable or interactable.
- Weather rendering is disabled locally; this does **not** change the server's weather state or gameplay mechanics.
- Third-party mods may use custom entity renderers, particles, or weather effects that bypass these vanilla hooks.
- No fixed FPS increase is guaranteed. Results depend on the device, world, render distance, other mods, and which workload is the bottleneck.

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

Compile and test in the target Minecraft/Pojav setup before relying on it in a world.
