package com.rscodelabs.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigUtil {
   static Properties properties;

    public static void loadProperties() {
        properties=new Properties();
        FileInputStream fileInputStream= null;
        try {
            fileInputStream = new FileInputStream("src/main/resources/configs/qa.properties");
            properties.load(fileInputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static String getProperty(String key) {
        loadProperties();
        return properties.getProperty(key);
    }

}
