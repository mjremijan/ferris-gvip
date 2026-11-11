package com.gumdojourney.gvip.config;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;

public class AppConfigTest {

    @Test
    public void loadUsesExplicitConfigOverride() throws IOException {
        Path tempDir = Files.createTempDirectory("gvip-config-");
        Path configFile = tempDir.resolve("gvip.properties");
        Files.writeString(configFile, "video.rootDirectory=C:/videos\n");

        String original = System.getProperty("gvip.config");
        try {
            System.setProperty("gvip.config", configFile.toString());

            AppConfig config = AppConfig.load();

            assertEquals("C:/videos", config.getVideoRootDirectory());
        } finally {
            if (original == null) {
                System.clearProperty("gvip.config");
            } else {
                System.setProperty("gvip.config", original);
            }
        }
    }
}
