# ZeroEntityTick

A deliberately aggressive FPS mod for Minecraft Java 1.20.1 + Fabric, made by Luzoree. No Vulkan is used or required.

## In-game settings

Open **Options** and press **ZeroEntityTick**. Each setting has an ON/OFF button and is saved immediately to:

`config/zeroentitytick.properties`

| Setting | Default | Effect |
|---|---:|---|
| `disableParticles` | `true` | Prevents standard Minecraft particles from being added. |
| `disableWeatherVisuals` | `true` | Skips the vanilla rain/snow rendering pass; it does not change actual weather state. |
| `disableMobTicks` | `true` | Cancels `MobEntity.tick()`, including normal mob AI/ticking. |
| `disableNonPlayerEntityTicks` | `true` | Skips ticking for all non-player entities on client and logical/server worlds where the mod is installed. |
| `hideNonPlayerEntities` | `true` | Skips vanilla rendering for non-player entities. |

## Important gameplay effects and limitations

- This is an aggressive performance preset, not a normal survival-friendly configuration.
- Stopping non-player entity ticks freezes mobs, dropped items, arrows/projectiles, XP orbs, vehicles, and other non-player entities. Some may stop moving, despawning, animating, or updating. Turn this setting OFF if gameplay interactions break.
- The mob tick switch remains separate, so mobs can stay frozen even after the all-non-player-entity switch is turned OFF.
- Hiding non-player entities also hides dropped items, arrows, item frames, boats, minecarts, and XP orbs when they use the vanilla entity dispatcher.
- Weather rendering and particles are client-side visual optimizations. The mod does not alter the server weather state.
- On a multiplayer server, server-side entity ticking is only affected if the mod is installed on that server. The client-side setting still stops client-world entity updates and rendering locally.
- Third-party mods can use custom renderers, particles, or ticking paths that bypass vanilla hooks.
- No fixed FPS increase is guaranteed. Gains depend on the device, world, render distance, and bottleneck.

## Target versions

- Minecraft: 1.20.1
- Fabric Loader: 0.15.11 or newer
- Java: 17
- No Vulkan dependency
