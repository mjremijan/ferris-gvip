package com.gumdojourney.gvip.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

public class AppConfig {
    public static final String CONFIG_PROPERTY = "gvip.config";
    public static final String CONFIG_ENV = "GVIP_CONFIG";

    private final Properties props = new Properties();

    private AppConfig() {}

    public static AppConfig load() throws IOException {
        AppConfig cfg = new AppConfig();
        Path p = resolveConfigPath();
        if (p != null) {
            try (InputStream is = Files.newInputStream(p)) {
                cfg.props.load(is);
                cfg.props.list(System.out);
            }
        }
        return cfg;
    }

    static Path resolveConfigPath() throws IOException {
        String override = System.getProperty(CONFIG_PROPERTY);
        if (override == null || override.trim().isEmpty()) {
            override = System.getenv(CONFIG_ENV);
        }
        if (override != null && !override.trim().isEmpty()) {
            Path configuredPath = Paths.get(override.trim()).toAbsolutePath().normalize();
            if (!Files.isRegularFile(configuredPath)) {
                throw new IOException("Configured properties file does not exist: " + configuredPath);
            }
            return configuredPath;
        }

        List<Path> candidatePaths = Arrays.asList(
            Paths.get("config", "gvip.properties").toAbsolutePath().normalize(),
            Paths.get("gvip.properties").toAbsolutePath().normalize(),
            Paths.get(System.getProperty("user.home"), ".gvip", "gvip.properties").toAbsolutePath().normalize()
        );

        for (Path candidate : candidatePaths) {
            if (Files.isRegularFile(candidate)) {
                return candidate;
            }
        }

        return null;
    }

    public String getVideoRootDirectory() {
        return props.getProperty("video.rootDirectory");
    }

    public String getStateFilePath() {
        return props.getProperty("state.file", "data/upload-state.json");
    }

    public String getYoutubeCredentialsFile() {
        return props.getProperty("youtube.credentialsFile");
    }

    public boolean isDryRun() {
        return Boolean.parseBoolean(props.getProperty("youtube.dryRun", "false"));
    }

    public String getOauthTokensDir() {
        return props.getProperty("oauth.tokensDir");
    }

     public String getIgnoreFilePath() {
        return props.getProperty("ignore.file", "data/ignore.txt");
    }
}
