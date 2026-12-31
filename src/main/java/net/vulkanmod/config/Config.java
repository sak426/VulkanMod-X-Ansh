package net.vulkanmod.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.vulkanmod.config.video.VideoModeSet;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;

public class Config {
    public VideoModeSet.VideoMode videoMode = VideoModeSet.getDummy().getVideoMode();
    public int windowMode = 0;

    // Mobile-safe & High-FPS defaults (VulkanMod X Ansh)
    public int advCulling = 1;
    public boolean indirectDraw = false;

    public boolean uniqueOpaqueLayer = true;
    public boolean entityCulling = true;
    public int device = -1;
    public boolean useWayland = false;

    public int ambientOcclusion = 1;
    public int frameQueueSize = 2;
    public int builderThreads = 2;

    public boolean backFaceCulling = true;
    public boolean textureAnimations = false;

    // Sodium-style extra toggles (VulkanMod X Ansh)
    public boolean fogEnabled = false;
    public boolean particlesEnabled = true;
    public boolean weatherEnabled = true;
    public boolean showFpsHud = true;

    public void write() {
        if (!Files.exists(CONFIG_PATH.getParent())) {
            try {
                Files.createDirectories(CONFIG_PATH.getParent());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        try {
            Files.write(CONFIG_PATH, Collections.singleton(GSON.toJson(this)));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static Path CONFIG_PATH;

    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .excludeFieldsWithModifiers(Modifier.PRIVATE)
            .create();

    public static Config load(Path path) {
        Config config = null;
        Config.CONFIG_PATH = path;

        if (Files.exists(path)) {
            try (FileReader fileReader = new FileReader(path.toFile())) {
                config = GSON.fromJson(fileReader, Config.class);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        if (config == null) {
            config = new Config();
            config.write();
        }

        return config;
    }
}
