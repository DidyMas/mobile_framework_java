package com.mobile.framework.utils;

import com.mobile.framework.config.ConfigManager;
import com.mobile.framework.config.ExecutionContext;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUtils {

    public static void initializeExecutionFolders() {
        try {
            Path base = Paths.get(ConfigManager.getFramework("reports.executions.dir"));
            Path executionRoot = base.resolve("execution_" + ExecutionContext.getTimestamp());
            Path screenshots = executionRoot.resolve("screenshots");
            Path allure = executionRoot.resolve("allure-results");
            Path html = executionRoot.resolve("html-report");

            Files.createDirectories(screenshots);
            Files.createDirectories(allure);
            Files.createDirectories(html);

            ExecutionContext.setExecutionRoot(executionRoot);
            ExecutionContext.setScreenshotsDir(screenshots);
            ExecutionContext.setAllureResultsDir(allure);
            ExecutionContext.setHtmlReportPath(html.resolve("execution-report.html"));
        } catch (IOException e) {
            throw new RuntimeException("No se pudieron crear carpetas de ejecución", e);
        }
    }
}