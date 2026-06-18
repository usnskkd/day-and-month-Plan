package com.example.plan.utils;
/** @author PLanxuli */
import org.springframework.util.StringUtils;

public final class TextUtil {
    private TextUtil() {
    }

    public static String trimToNull(String value) {
        if (!StringUtils.hasText(value)) {
            return null;
        }
        return value.trim();
    }
}
