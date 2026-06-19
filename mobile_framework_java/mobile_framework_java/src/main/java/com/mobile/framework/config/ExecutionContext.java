package com.mobile.framework.config;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExecutionContext {

    private static final String TIMESTAMP =
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

    private static Path executionRoot;
    private static Path screenshotsDir;
    private static Path allureResultsDir;
    private static Path htmlReportPath;

    public static String getTimestamp() {
        return TIMESTAMP;
    }

    public static Path getExecutionRoot() {
        return executionRoot;
    }

    public static void setExecutionRoot(Path executionRoot) {
        ExecutionContext.executionRoot = executionRoot;
    }

    public static Path getScreenshotsDir() {
        return screenshotsDir;
    }

    public static void setScreenshotsDir(Path screenshotsDir) {
        ExecutionContext.screenshotsDir = screenshotsDir;
    }

    public static Path getAllureResultsDir() {
        return allureResultsDir;
    }

    public static void setAllureResultsDir(Path allureResultsDir) {
        ExecutionContext.allureResultsDir = allureResultsDir;
    }

    public static Path getHtmlReportPath() {
        return htmlReportPath;
    }

    public static void setHtmlReportPath(Path htmlReportPath) {
        ExecutionContext.htmlReportPath = htmlReportPath;
    }
}