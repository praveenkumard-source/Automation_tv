package com.framework.config;

import org.json.JSONObject;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ConfigLoader {
    private static JSONObject config;

    static {
        try (InputStream is = ConfigLoader.class.getClassLoader().getResourceAsStream("config.json")) {
            if (is == null) {
                throw new RuntimeException("config.json not found in classpath");
            }
            Scanner scanner = new Scanner(is, StandardCharsets.UTF_8.name());
            String jsonText = scanner.useDelimiter("\\A").next();
            config = new JSONObject(jsonText);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.json", e);
        }
    }

    public static String get(String key) {
        // Priority: System Property (-Dkey=value) > config.json
        String systemVal = System.getProperty(key);
        if (systemVal != null && !systemVal.isEmpty()) {
            return systemVal;
        }
        return config != null ? config.optString(key, "") : "";
    }

    public static String get(String key, String defaultValue) {
        String systemVal = System.getProperty(key);
        if (systemVal != null && !systemVal.isEmpty()) {
            return systemVal;
        }
        return config != null ? config.optString(key, defaultValue) : defaultValue;
    }
}
