package com.mobile.tests.hooks;

import com.mobile.framework.config.ConfigManager;
import com.mobile.framework.driver.AppiumServiceManager;
import com.mobile.framework.driver.DriverFactory;
import com.mobile.framework.reports.HtmlReportManager;
import com.mobile.framework.reports.ScenarioResult;
import com.mobile.framework.reports.StepEvidence;
import com.mobile.framework.utils.FileUtils;
import com.mobile.framework.utils.MailUtils;
import com.mobile.framework.utils.ScreenshotUtils;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;

public class Hooks {

    private ScenarioResult currentScenario;
    private long startTime;

    @BeforeAll
    public static void beforeAll() {
        FileUtils.initializeExecutionFolders();
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        currentScenario = new ScenarioResult(
                scenario.getUri().toString(),
                scenario.getName()
        );
        startTime = System.currentTimeMillis();

        DriverFactory.initializeDriver();
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        boolean takeOnPass = Boolean.parseBoolean(ConfigManager.getFramework("screenshots.on.pass"));
        boolean takeOnFail = Boolean.parseBoolean(ConfigManager.getFramework("screenshots.on.fail"));

        String stepStatus = scenario.isFailed() ? "FAILED" : "PASSED";

        if ((scenario.isFailed() && takeOnFail) || (!scenario.isFailed() && takeOnPass)) {
            String base64 = ScreenshotUtils.takeBase64Screenshot();
            currentScenario.addEvidence(new StepEvidence("Executed step", stepStatus, base64));
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (currentScenario != null) {
            currentScenario.setStatus(scenario.isFailed() ? "FAILED" : "PASSED");
            currentScenario.setDurationMs(System.currentTimeMillis() - startTime);
            HtmlReportManager.addScenarioResult(currentScenario);
        }

        DriverFactory.quitDriver();
    }

    @AfterAll
    public static void afterAll() {
        HtmlReportManager.generate();

        boolean sendEmail = Boolean.parseBoolean(
                System.getProperty("sendEmail", ConfigManager.getFramework("send.email"))
        );

        if (sendEmail) {
            MailUtils.sendExecutionEmail();
        }

        AppiumServiceManager.stopService();
    }
}