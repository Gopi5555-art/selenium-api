package com.automation.ui.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Test runner for Checkout feature tests
 */
@CucumberOptions(
    features = "src/test/resources/features/checkout.feature",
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
public class CheckoutTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
