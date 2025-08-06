package com.ecommerce.utils;

import java.util.LinkedHashMap;
import java.util.Map;

public class ResponseUtils {
    public static Map<String, Object> success(Object data) {
        LinkedHashMap<String, Object> response = new LinkedHashMap<>();
        response.put("message", "success");
        response.put("data", data);
        return response;
    }

    public static Map<String, Object> error(String message) {
        LinkedHashMap<String, Object> response = new LinkedHashMap<>();
        response.put("message", message);
        return response;
    }
}
