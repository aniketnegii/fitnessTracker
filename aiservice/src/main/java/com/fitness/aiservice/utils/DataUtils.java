package com.fitness.aiservice.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class DataUtils {

    public static <T> List<String> convertToColonSeparatedList(List<T> objects) {
        return objects.stream()
                .map(DataUtils::formatFields)
                .collect(Collectors.toList());
    }

    private static String formatFields(Object obj) {
        Field[] fields = obj.getClass().getDeclaredFields();
        return Arrays.stream(fields)
                .map(field -> {
                    try {
                        field.setAccessible(true); // Access private fields
                        return Objects.toString(field.get(obj), "");
                    } catch (IllegalAccessException e) {
                        return "";
                    }
                })
                .filter(str -> !str.isEmpty())
                .collect(Collectors.joining(":"));
    }

    public static String toNameValueString(Object obj) {
        Field[] fields = obj.getClass().getDeclaredFields();

        return Arrays.stream(fields)
                .map(field -> {
                    try {
                        field.setAccessible(true);
                        String name = field.getName();
                        // Capitalize first letter for readability
                        String formattedName = name.substring(0, 1).toUpperCase() + name.substring(1);
                        Object value = field.get(obj);
                        return formattedName + ": " + (value != null ? value.toString() : "N/A");
                    } catch (IllegalAccessException e) {
                        return "";
                    }
                })
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(" | "));
    }
}
