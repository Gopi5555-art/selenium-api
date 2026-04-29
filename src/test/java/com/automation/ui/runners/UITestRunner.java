package com.automation.ui.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Main test runner for all UI tests
 */
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.automation.ui.stepDefinitions",
    plugin = {
        "pretty",
        "html:test-reports/cucumber-report.html",
        "json:target/cucumber-report.json",
        "junit:target/cucumber-report.xml"
    },
    monochrome = true,
    dryRun = false
)
public class UITestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
