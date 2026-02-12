package com.ecommerce.utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

        private static Properties prop;

        // Method to get value from config.properties
        public static String get(String key) {
            if (prop == null) {
                try {
                    prop = new Properties();
                    FileInputStream fis = new FileInputStream(
                            "src/test/resources/config/config.properties"
                    );
                    prop.load(fis);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return prop.getProperty(key);
        }
    }


