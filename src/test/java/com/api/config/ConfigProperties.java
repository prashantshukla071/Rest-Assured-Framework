package test.java.com.api.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration properties manager for REST Assured API Tests
 */
public class ConfigProperties {
    private static Properties prop;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config.properties";

    static {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH);
            prop.load(fis);
            fis.close();
        } catch (IOException e) {
            System.err.println("Config file not found at: " + CONFIG_FILE_PATH);
            e.printStackTrace();
        }
    }

    /**
     * Get the base URI from config
     */
    public static String getBaseUri() {
        return getProperty("base_uri");
    }

    /**
     * Get base path from config
     */
    public static String getBasePath() {
        return getProperty("base_path");
    }

    /**
     * Get port from config
     */
    public static int getPort() {
        return Integer.parseInt(getProperty("port"));
    }

    /**
     * Get request timeout from config
     */
    public static long getRequestTimeout() {
        return Long.parseLong(getProperty("request_timeout"));
    }

    /**
     * Get any property value
     */
    public static String getProperty(String key) {
        String value = prop.getProperty(key);
        if (value == null) {
            System.err.println("Property '" + key + "' not found in config.properties");
        }
        return value;
    }

    /**
     * Get property with default value if not found
     */
    public static String getProperty(String key, String defaultValue) {
        return prop.getProperty(key, defaultValue);
    }
}
