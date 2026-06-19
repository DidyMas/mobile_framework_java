package com.mobile.framework.reports;

import com.mobile.framework.config.ExecutionContext;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class HtmlReportManager {

    private static final List<ScenarioResult> RESULTS = new ArrayList<>();

    public static void addScenarioResult(ScenarioResult result) {
        RESULTS.add(result);
    }

    public static List<ScenarioResult> getResults() {
        return RESULTS;
    }

    public static void generate() {
        long passed = RESULTS.stream().filter(r -> "PASSED".equalsIgnoreCase(r.getStatus())).count();
        long failed = RESULTS.stream().filter(r -> "FAILED".equalsIgnoreCase(r.getStatus())).count();
        long total = RESULTS.size();

        StringBuilder html = new StringBuilder();
        html.append("<html><head><meta charset='UTF-8'><title>Execution Report</title>");
        html.append("<style>");
        html.append("body{font-family:Arial;margin:20px;background:#f7f7f7;color:#222;}");
        html.append(".card{background:#fff;border-radius:10px;padding:16px;margin-bottom:16px;box-shadow:0 2px 8px rgba(0,0,0,.08);}");
        html.append(".passed{color:#0a8a2a;font-weight:bold;}");
        html.append(".failed{color:#c62828;font-weight:bold;}");
        html.append(".step{margin:10px 0;padding:10px;border-left:4px solid #ccc;background:#fafafa;}");
        html.append("img{max-width:280px;border:1px solid #ddd;border-radius:6px;margin-top:8px;}");
        html.append("</style></head><body>");

        html.append("<h1>Mobile Automation Execution Report</h1>");
        html.append("<p><b>Execution:</b> ").append(ExecutionContext.getTimestamp()).append("</p>");
        html.append("<p><b>Total:</b> ").append(total)
                .append(" | <span class='passed'>Passed: ").append(passed)
                .append("</span> | <span class='failed'>Failed: ").append(failed).append("</span></p>");

        for (ScenarioResult result : RESULTS) {
            html.append("<div class='card'>");
            html.append("<h2>").append(result.getFeatureName()).append("</h2>");
            html.append("<h3>").append(result.getScenarioName()).append("</h3>");
            html.append("<p>Status: <span class='")
                    .append("PASSED".equalsIgnoreCase(result.getStatus()) ? "passed" : "failed")
                    .append("'>")
                    .append(result.getStatus())
                    .append("</span></p>");
            html.append("<p>Duration(ms): ").append(result.getDurationMs()).append("</p>");

            for (StepEvidence evidence : result.getEvidences()) {
                html.append("<div class='step'>");
                html.append("<b>Step:</b> ").append(evidence.getStepName()).append("<br>");
                html.append("<b>Status:</b> ").append(evidence.getStatus()).append("<br>");
                if (evidence.getScreenshotBase64() != null && !evidence.getScreenshotBase64().isBlank()) {
                    html.append("<img src='data:image/png;base64,")
                            .append(evidence.getScreenshotBase64())
                            .append("'/>");
                }
                html.append("</div>");
            }
            html.append("</div>");
        }

        html.append("</body></html>");

        try {
            Files.writeString(ExecutionContext.getHtmlReportPath(), html.toString());
        } catch (IOException e) {
            throw new RuntimeException("No se pudo generar HTML report", e);
        }
    }
}