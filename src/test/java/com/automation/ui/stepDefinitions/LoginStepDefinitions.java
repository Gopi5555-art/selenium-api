package com.automation.ui.stepDefinitions;

import com.automation.framework.config.ConfigManager;
import com.automation.framework.core.DriverManager;
import com.automation.framework.pages.*;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

/**
 * Step definitions for login scenarios
 */
public class LoginStepDefinitions {

    private WebDriver driver;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        String browser = ConfigManager.getBrowser();
        DriverManager.initializeDriver(browser);
        this.driver = DriverManager.getDriver();
        this.loginPage = new LoginPage(driver);
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("User navigates to Sauce Demo application")
    public void navigateToApplication() {
        String baseUrl = ConfigManager.getBaseUrl();
        loginPage.navigateToLoginPage(baseUrl);
    }

    @When("User logs in with username {string} and password {string}")
    public void loginWithCredentials(String username, String password) {
        loginPage.login(username, password);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Then("User should see error message containing {string}")
    public void verifyErrorMessage(String expectedErrorText) {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message is not displayed");
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains(expectedErrorText), 
            "Expected error text not found. Actual: " + actualError);
    }

    @When("User logs in with valid credentials")
    public void loginWithValidCredentials() {
        loginPage.login("standard_user", "secret_sauce");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Then("User should be logged in successfully")
    public void verifyLoginSuccess() {
        Assert.assertFalse(loginPage.isErrorMessageDisplayed(), 
            "Error message is displayed - login failed");
    }

    @And("User should see the products page")
    public void verifyProductsPageDisplayed() {
        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
            "Products page is not displayed");
    }
}
