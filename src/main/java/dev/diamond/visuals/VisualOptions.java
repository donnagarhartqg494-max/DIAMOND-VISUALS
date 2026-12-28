package dev.diamond.visuals;

import net.minecraft.client.MinecraftClient;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

public final class VisualOptions {
    private static File configFile;

    public static boolean fps = true;
    public static boolean coordinates = true;
    public static boolean clock = false;
    public static boolean keystrokes = false;
    public static boolean armor = true;
    public static boolean cyanAccent = true;

    private VisualOptions() {}

    public static void load() {
        File configDir = new File(MinecraftClient.getInstance().runDirectory, "config");
        if (!configDir.exists() && !configDir.mkdirs()) return;
        configFile = new File(configDir, "diamond-visuals.properties");
        if (!configFile.isFile()) return;

        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream(configFile)) {
            properties.load(input);
            fps = Boolean.parseBoolean(properties.getProperty("fps", "true"));
            coordinates = Boolean.parseBoolean(properties.getProperty("coordinates", "true"));
            clock = Boolean.parseBoolean(properties.getProperty("clock", "false"));
            keystrokes = Boolean.parseBoolean(properties.getProperty("keystrokes", "false"));
            armor = Boolean.parseBoolean(properties.getProperty("armor", "true"));
            cyanAccent = Boolean.parseBoolean(properties.getProperty("cyanAccent", "true"));
        } catch (Exception ignored) {
            // Retain defaults when the local preferences file cannot be read.
        }
    }

    public static void save() {
        if (configFile == null) {
            File configDir = new File(MinecraftClient.getInstance().runDirectory, "config");
            if (!configDir.exists() && !configDir.mkdirs()) return;
            configFile = new File(configDir, "diamond-visuals.properties");
        }

        Properties properties = new Properties();
        properties.setProperty("fps", Boolean.toString(fps));
        properties.setProperty("coordinates", Boolean.toString(coordinates));
        properties.setProperty("clock", Boolean.toString(clock));
        properties.setProperty("keystrokes", Boolean.toString(keystrokes));
        properties.setProperty("armor", Boolean.toString(armor));
        properties.setProperty("cyanAccent", Boolean.toString(cyanAccent));

        try (FileOutputStream output = new FileOutputStream(configFile)) {
            properties.store(output, "DIAMOND VISUALS local preferences");
        } catch (Exception ignored) {
            // Saving preferences must never affect gameplay.
        }
    }

    public static void reset() {
        fps = true;
        coordinates = true;
        clock = false;
        keystrokes = false;
        armor = true;
        cyanAccent = true;
    }
}
