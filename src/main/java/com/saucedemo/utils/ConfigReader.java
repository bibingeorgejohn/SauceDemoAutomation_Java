package com.saucedemo.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    static {
        try {
            properties = new Properties();
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            System.err.println("Failed to load config.properties file: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getUrl() {
        return getProperty("url");
    }

    public static String getBrowser() {
        return getProperty("browser");
    }

    public static int getTimeout() {
        return Integer.parseInt(getProperty("timeout"));
    }

    public static String getStandardUsername() {
        return getProperty("standard_username");
    }

    public static String getLockedOutUsername() {
        return getProperty("locked_out_username");
    }

    public static String getInvalidUsername() {
        return getProperty("invalid_username");
    }

    public static String getPassword() {
        return getProperty("password");
    }

    public static String getInvalidPassword() {
        return getProperty("invalid_password");
    }
}
