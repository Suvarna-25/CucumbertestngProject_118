package com.rscodelabs.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.Map;

public class JsonUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Read JSON file and return as a Map
     * @param filePath - Path to the JSON file
     * @return Map containing key-value pairs from JSON
     */
    public static Map<String, Object> readJsonFile(String filePath) {
        try {
            return objectMapper.readValue(new File(filePath), Map.class);
        } catch (Exception e) {
            System.out.println("Error reading JSON file: " + e.getMessage());
            return null;
        }
    }

    /**
     * Read JSON file and convert to specific class
     * @param filePath - Path to the JSON file
     * @param valueType - Class type to convert to
     * @return Object of the specified type
     */
    public static <T> T readJsonFileAsObject(String filePath, Class<T> valueType) {
        try {
            return objectMapper.readValue(new File(filePath), valueType);
        } catch (Exception e) {
            System.out.println("Error reading JSON file: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get a specific value from JSON file
     * @param filePath - Path to the JSON file
     * @param key - Key to retrieve
     * @return Value for the given key
     */
    public static Object getValueFromJson(String filePath, String key) {
        Map<String, Object> jsonData = readJsonFile(filePath);
        if (jsonData != null) {
            return jsonData.get(key);
        }
        return null;
    }
}
