package com.mobile.framework.reports;

public class StepEvidence {
    private String stepName;
    private String status;
    private String screenshotBase64;

    public StepEvidence(String stepName, String status, String screenshotBase64) {
        this.stepName = stepName;
        this.status = status;
        this.screenshotBase64 = screenshotBase64;
    }

    public String getStepName() {
        return stepName;
    }

    public String getStatus() {
        return status;
    }

    public String getScreenshotBase64() {
        return screenshotBase64;
    }
}