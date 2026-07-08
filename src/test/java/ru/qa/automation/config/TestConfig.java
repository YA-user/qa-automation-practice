package ru.qa.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TestConfig {

    private static final Properties PROPERTIES = loadProperties();

    private TestConfig() {
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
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
                .getResourceAsStream("testdata.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException("Файл testdata.properties не найден в src/test/resources");
            }
            properties.load(inputStream);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Не удалось прочитать testdata.properties", exception);
        }
    }
}
