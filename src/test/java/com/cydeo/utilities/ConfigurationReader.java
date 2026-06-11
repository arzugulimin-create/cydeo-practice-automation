package com.cydeo.utilities;

import io.github.cdimascio.dotenv.Dotenv;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigurationReader {
    private static Properties properties = new Properties();
    private static Dotenv dotenv;

    static {
        try {
            // Load dotenv configurations if present
            try {
                dotenv = Dotenv.configure().ignoreIfMissing().load();
            } catch (Exception e) {
                // Ignore if dotenv is not loaded
            }

            // Load properties file configuration
            FileInputStream file = new FileInputStream("configuration.properties");
            properties.load(file);
            file.close();
        } catch (IOException e) {
            System.out.println("configuration.properties file was not found!");
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        String value = null;
        
        // 1. Check dotEnv file variables
        if (dotenv != null) {
            try {
                value = dotenv.get(key);
            } catch (Exception e) {
                // Ignore
            }
            if (value == null) {
                try {
                    value = dotenv.get(key.toUpperCase().replace(".", "_"));
                } catch (Exception e) {
                    // Ignore
                }
            }
        }

        // 2. Check System environment variables
        if (value == null) {
            value = System.getenv(key);
        }
        if (value == null) {
            value = System.getenv(key.toUpperCase().replace(".", "_"));
        }

        // 3. Check System properties (-Dkey=value)
        if (value == null) {
            value = System.getProperty(key);
        }

        // 4. Fallback to properties file
        if (value == null) {
            value = properties.getProperty(key);
        }

        return value;
    }
}
