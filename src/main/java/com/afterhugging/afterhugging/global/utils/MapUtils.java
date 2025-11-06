package com.afterhugging.afterhugging.global.utils;

import lombok.experimental.UtilityClass;

import java.util.Map;

@UtilityClass
public class MapUtils {

    public String getOrNull(Map<String, Object> response, String key) {
        if (response == null) {
            return null;
        }
        return response.get(key) != null ? response.get(key).toString() : null;
    }
}
