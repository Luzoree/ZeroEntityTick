package dev.luzoree.zeroentitytick;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class ZeroEntityTick implements ModInitializer {
    public static volatile boolean DISABLE_MOB_TICKS = true;
    public static volatile boolean DISABLE_NON_PLAYER_ENTITY_TICKS = true;
    public static volatile boolean HIDE_NON_PLAYER_ENTITIES = true;
    public static volatile boolean DISABLE_PARTICLES = true;
    public static volatile boolean DISABLE_WEATHER_VISUALS = true;

    private static Path getConfigPath() {
        return FabricLoader.getInstance().getConfigDir().resolve("zeroentitytick.properties");
    }

    @Override
    public void onInitialize() {
        loadConfig();
    }

    public static synchronized void loadConfig() {
        Properties properties = new Properties();
        Path path = getConfigPath();

        if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path)) {
                properties.load(reader);
            } catch (IOException | IllegalArgumentException exception) {
                System.err.println("[ZeroEntityTick] Could not read config; using max-FPS defaults: " + exception.getMessage());
            }
        }

        DISABLE_PARTICLES = Boolean.parseBoolean(properties.getProperty("disableParticles", "true"));
        DISABLE_WEATHER_VISUALS = Boolean.parseBoolean(properties.getProperty("disableWeatherVisuals", "true"));
        DISABLE_MOB_TICKS = Boolean.parseBoolean(properties.getProperty("disableMobTicks", "true"));
        DISABLE_NON_PLAYER_ENTITY_TICKS = Boolean.parseBoolean(properties.getProperty("disableNonPlayerEntityTicks", "true"));
        HIDE_NON_PLAYER_ENTITIES = Boolean.parseBoolean(properties.getProperty("hideNonPlayerEntities", "true"));

        if (!Files.exists(path)) {
            saveConfig();
        }
    }

    public static synchronized void saveConfig() {
        Properties properties = new Properties();
        properties.setProperty("disableParticles", Boolean.toString(DISABLE_PARTICLES));
        properties.setProperty("disableWeatherVisuals", Boolean.toString(DISABLE_WEATHER_VISUALS));
        properties.setProperty("disableMobTicks", Boolean.toString(DISABLE_MOB_TICKS));
        properties.setProperty("disableNonPlayerEntityTicks", Boolean.toString(DISABLE_NON_PLAYER_ENTITY_TICKS));
        properties.setProperty("hideNonPlayerEntities", Boolean.toString(HIDE_NON_PLAYER_ENTITIES));

        Path path = getConfigPath();
        try {
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path)) {
                properties.store(writer, "ZeroEntityTick settings. You can also change these in Options > ZeroEntityTick.");
            }
        } catch (IOException exception) {
            System.err.println("[ZeroEntityTick] Could not save config: " + exception.getMessage());
        }
    }
}
