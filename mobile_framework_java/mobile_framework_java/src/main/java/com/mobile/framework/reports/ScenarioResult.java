package com.mobile.framework.reports;

import java.util.ArrayList;
import java.util.List;

public class ScenarioResult {
    private String featureName;
    private String scenarioName;
    private String status;
    private long durationMs;
    private final List<StepEvidence> evidences = new ArrayList<>();

    public ScenarioResult(String featureName, String scenarioName) {
        this.featureName = featureName;
        this.scenarioName = scenarioName;
    }

    public void addEvidence(StepEvidence evidence) {
        evidences.add(evidence);
    }

    public List<StepEvidence> getEvidences() {
        return evidences;
    }

    public String getFeatureName() {
        return featureName;
    }

    public String getScenarioName() {
        return scenarioName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getDurationMs() {
        return durationMs;
    }

    public void setDurationMs(long durationMs) {
        this.durationMs = durationMs;
    }
}