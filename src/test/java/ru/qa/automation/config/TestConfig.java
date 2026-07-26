package ru.qa.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public final class TestConfig {

    private static final Properties PROPERTIES = loadProperties();

    private TestConfig() {
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }

    public static String getRequired(String key) {
        String value = get(key);
        if (value == null) {
            throw new IllegalArgumentException("В конфиге нет значения для ключа: " + key);
        }
        return value;
    }

    public static int getInt(String key) {
        return Integer.parseInt(getRequired(key));
    }

    public static String dadataToken() {
        return System.getenv("DADATA_TOKEN");
    }

    public static boolean hasDadataToken() {
        String token = dadataToken();
        return token != null && !token.isBlank();
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream inputStream = TestConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException("Файл config.properties не найден в src/test/resources");
            }
            properties.load(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Не удалось прочитать config.properties", exception);
        }
    }
}
