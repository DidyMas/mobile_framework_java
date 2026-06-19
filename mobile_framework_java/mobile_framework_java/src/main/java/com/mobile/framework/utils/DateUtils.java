package com.mobile.framework.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtils {

    private static final DateTimeFormatter EXECUTION_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private static final DateTimeFormatter HUMAN_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static String getExecutionTimestamp() {
        return LocalDateTime.now().format(EXECUTION_FORMAT);
    }

    public static String getHumanTimestamp() {
        return LocalDateTime.now().format(HUMAN_FORMAT);
    }
}