package com.automation.framework.config;

import java.io.*;
import java.util.Properties;

/**
 * Configuration Manager to read and manage properties from config file
 */
public class ConfigManager {

    private static Properties properties;

    static {
        loadProperties();
    }

    /**
     * Load properties from config file
     */
    private static void loadProperties() {
        properties = new Properties();
        try {
            String configPath = "src/test/resources/config/config.properties";
            FileInputStream fis = new FileInputStream(configPath);
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            System.err.println("Failed to load config file: " + e.getMessage());
        }
    }

    /**
     * Get property value
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Get property value with default
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Get base URL
     */
    public static String getBaseUrl() {
        return getProperty("base.url");
    }

    /**
     * Get browser name
     */
    public static String getBrowser() {
        return getProperty("browser", "chrome");
    }

    /**
     * Get implicit wait
     */
    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait", "10"));
    }

    /**
     * Get explicit wait
     */
    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait", "15"));
    }

    /**
     * Get API base URL
     */
    public static String getApiBaseUrl() {
        return getProperty("api.base.url");
    }

    /**
     * Get parallel threads count
     */
    public static int getParallelThreads() {
        return Integer.parseInt(getProperty("parallel.threads", "4"));
    }

    /**
     * Get screenshot on failure flag
     */
    public static boolean shouldTakeScreenshotOnFailure() {
        return Boolean.parseBoolean(getProperty("take.screenshot.on.failure", "true"));
    }
}
