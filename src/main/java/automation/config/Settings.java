package automation.config;

import java.net.URI;
import java.time.Duration;
import java.util.Properties;
import java.io.IOException;
import java.io.UncheckedIOException;

public final class Settings {
    private Settings() {}
    private static final Properties DEFAULTS = loadDefaults();

    private static Properties loadDefaults() {
        String env = System.getProperty("env", System.getenv().getOrDefault("UI_ENV", "local"));
        if (!env.matches("local|qa|dev|staging")) throw new IllegalArgumentException("Unknown environment: " + env);
        Properties defaults = new Properties();
        try (var input = Settings.class.getResourceAsStream("/config/" + env + ".properties")) {
            if (input == null) throw new IllegalStateException("Missing configuration for " + env);
            defaults.load(input);
            return defaults;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static String get(String key, String fallback) {
        String variable = "UI_" + key.toUpperCase(java.util.Locale.ROOT);
        return System.getProperty(key, System.getenv().getOrDefault(variable, DEFAULTS.getProperty(key, fallback))).trim();
    }

    public static Duration timeout() {
        int seconds = Integer.parseInt(get("timeout", "15"));
        if (seconds < 1) throw new IllegalArgumentException("timeout must be positive");
        return Duration.ofSeconds(seconds);
    }

    public static String deploymentUrl() {
        URI uri = URI.create(get("base_url", ""));
        if (uri.getHost() == null || uri.getUserInfo() != null ||
                !("https".equalsIgnoreCase(uri.getScheme()) || "http".equalsIgnoreCase(uri.getScheme()))) {
            throw new IllegalArgumentException("Set UI_BASE_URL to an HTTP(S) application URL without credentials");
        }
        return uri.toString();
    }
}
