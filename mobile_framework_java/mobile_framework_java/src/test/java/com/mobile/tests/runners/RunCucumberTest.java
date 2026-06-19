package com.mobile.tests.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.mobile.tests.steps", "com.mobile.tests.hooks"},
        plugin = {
                "pretty",
                "summary"
        },
        tags = "not @ignore"
)
public class RunCucumberTest {
}