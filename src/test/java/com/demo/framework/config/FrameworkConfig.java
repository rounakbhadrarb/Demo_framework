package com.demo.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Reads framework.properties; any key can be overridden with a JVM system property. */
public final class FrameworkConfig {

    private static final Properties PROPS = load();

    private FrameworkConfig() {
    }

    private static Properties load() {
        Properties props = new Properties();
        try (InputStream in = FrameworkConfig.class.getClassLoader().getResourceAsStream("framework.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read framework.properties", e);
        }
        return props;
    }

    public static String get(String key) {
        return System.getProperty(key, PROPS.getProperty(key));
    }

    public static String baseUrl() {
        return get("baseUrl");
    }

    public static int timeoutMs() {
        return Integer.parseInt(get("timeoutMs"));
    }
}
