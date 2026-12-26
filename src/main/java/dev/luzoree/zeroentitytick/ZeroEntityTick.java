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
    public static boolean DISABLE_MOB_TICKS = true;
    public static boolean HIDE_NON_PLAYER_ENTITIES = true;
    public static boolean DISABLE_PARTICLES = true;
    public static boolean DISABLE_WEATHER_VISUALS = true;

    @Override
    public void onInitialize() {
        loadConfig();
    }

    private static void loadConfig() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("zeroentitytick.properties");
        Properties properties = new Properties();

        if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path)) {
                properties.load(reader);
            } catch (IOException exception) {
                System.err.println("[ZeroEntityTick] Could not read config: " + exception.getMessage());
            }
        } else {
            properties.setProperty("disableMobTicks", "true");
            properties.setProperty("hideNonPlayerEntities", "true");
            properties.setProperty("disableParticles", "true");
            properties.setProperty("disableWeatherVisuals", "true");
            try {
                Files.createDirectories(path.getParent());
                try (Writer writer = Files.newBufferedWriter(path)) {
                    properties.store(writer, "ZeroEntityTick settings. Set true or false, then restart Minecraft.");
                }
            } catch (IOException exception) {
                System.err.println("[ZeroEntityTick] Could not create config: " + exception.getMessage());
            }
        }

        DISABLE_MOB_TICKS = Boolean.parseBoolean(properties.getProperty("disableMobTicks", "true"));
        HIDE_NON_PLAYER_ENTITIES = Boolean.parseBoolean(properties.getProperty("hideNonPlayerEntities", "true"));
        DISABLE_PARTICLES = Boolean.parseBoolean(properties.getProperty("disableParticles", "true"));
        DISABLE_WEATHER_VISUALS = Boolean.parseBoolean(properties.getProperty("disableWeatherVisuals", "true"));
    }
}