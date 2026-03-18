package test.java.com.api.utilities;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

/**
 * JSON utility class for JSON operations
 */
public class JSONUtility {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Convert object to JSON string
     */
    public static String toJsonString(Object object) {
        return gson.toJson(object);
    }

    /**
     * Parse JSON string to JsonObject
     */
    public static JsonObject parseJsonString(String jsonString) {
        return gson.fromJson(jsonString, JsonObject.class);
    }

    /**
     * Convert JSON string to object of specified class
     */
    public static <T> T fromJsonString(String jsonString, Class<T> classOfT) {
        return gson.fromJson(jsonString, classOfT);
    }

    /**
     * Pretty print JSON string
     */
    public static String prettyPrintJson(String jsonString) {
        return gson.toJson(parseJsonString(jsonString));
    }

    /**
     * Get value from JSON by path
     */
    public static Object getValueFromJson(String jsonString, String jsonPath) {
        JsonObject jsonObject = parseJsonString(jsonString);
        return jsonObject.get(jsonPath);
    }
}
