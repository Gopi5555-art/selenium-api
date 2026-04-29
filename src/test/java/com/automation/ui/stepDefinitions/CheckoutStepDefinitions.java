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
import java.util.Map;

/**
 * Step definitions for checkout scenarios
 */
public class CheckoutStepDefinitions {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutStepOnePage checkoutStepOne;
    private CheckoutStepTwoPage checkoutStepTwo;
    private OrderCompletionPage completionPage;

    @Before
    public void setUp() {
        String browser = ConfigManager.getBrowser();
        DriverManager.initializeDriver(browser);
        this.driver = DriverManager.getDriver();
        this.loginPage = new LoginPage(driver);
        this.productsPage = new ProductsPage(driver);
        this.cartPage = new CartPage(driver);
        this.checkoutStepOne = new CheckoutStepOnePage(driver);
        this.checkoutStepTwo = new CheckoutStepTwoPage(driver);
        this.completionPage = new OrderCompletionPage(driver);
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
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
            "Products page is not displayed");
    }

    @When("User adds the two most expensive products to cart")
    public void addMostExpensiveProductsToCart() {
        productsPage.addMostExpensiveProductsToCart(2);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @And("User clicks on the cart button")
    public void clickCartButton() {
        productsPage.clickCartLink();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Then("User should be navigated to cart page")
    public void verifyCartPageDisplayed() {
        Assert.assertTrue(cartPage.isCartPageDisplayed(), 
            "Cart page is not displayed");
    }

    @And("User should see the products in cart")
    public void verifyProductsInCart() {
        Assert.assertTrue(cartPage.getCartItemCount() >= 2, 
            "Expected at least 2 products in cart, but found: " + cartPage.getCartItemCount());
    }

    @When("User clicks on checkout button")
    public void clickCheckoutButton() {
        cartPage.clickCheckoutButton();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Then("User should be navigated to checkout page")
    public void verifyCheckoutPageDisplayed() {
        Assert.assertTrue(checkoutStepOne.isCheckoutPageDisplayed(), 
            "Checkout page is not displayed");
    }

    @When("User fills checkout form with following details:")
    public void fillCheckoutForm(Map<String, String> dataTable) {
        String firstName = dataTable.get("firstName");
        String lastName = dataTable.get("lastName");
        String postalCode = dataTable.get("postalCode");
        
        checkoutStepOne.fillCheckoutForm(firstName, lastName, postalCode);
    }

    @And("User clicks continue button")
    public void clickContinueButton() {
        checkoutStepOne.clickContinueButton();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Then("User should be navigated to checkout overview page")
    public void verifyCheckoutOverviewPageDisplayed() {
        Assert.assertTrue(checkoutStepTwo.isCheckoutStepTwoPageDisplayed(), 
            "Checkout overview page is not displayed");
    }

    @And("User should see the subtotal amount")
    public void verifySubtotalAmount() {
        String subtotal = checkoutStepTwo.getSubtotalAmount();
        Assert.assertFalse(subtotal.isEmpty(), 
            "Subtotal amount is not displayed");
        System.out.println("Subtotal: " + subtotal);
    }

    @And("URL should contain {string}")
    public void verifyUrlContains(String urlPart) {
        checkoutStepTwo.waitForUrlToContain(urlPart);
        String currentUrl = checkoutStepTwo.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains(urlPart), 
            "URL does not contain: " + urlPart + ". Current URL: " + currentUrl);
    }

    @When("User clicks finish button")
    public void clickFinishButton() {
        checkoutStepTwo.clickFinishButton();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Then("User should see thank you and dispatch messages")
    public void verifySuccessMessages() {
        Assert.assertTrue(completionPage.isOrderCompletionPageDisplayed(), 
            "Order completion page is not displayed");
        Assert.assertTrue(completionPage.areSuccessMessagesPresent(), 
            "Success messages are not present");
        System.out.println("Completion Message: " + completionPage.getCompletionMessage());
        System.out.println("Order Message: " + completionPage.getOrderMessage());
    }
}
