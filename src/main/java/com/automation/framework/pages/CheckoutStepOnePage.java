package com.automation.framework.pages;

import com.automation.framework.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Checkout Step One Page Object Model
 */
public class CheckoutStepOnePage extends BasePage {

    @FindBy(xpath = "//span[@class='title']")
    private WebElement pageTitle;

    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if checkout page is displayed
     */
    public boolean isCheckoutPageDisplayed() {
        return isElementDisplayed(pageTitle) && getText(pageTitle).equals("Checkout: Your Information");
    }

    /**
     * Fill checkout form
     */
    public void fillCheckoutForm(String firstName, String lastName, String postalCode) {
        sendKeys(firstNameField, firstName);
        sendKeys(lastNameField, lastName);
        sendKeys(postalCodeField, postalCode);
    }

    /**
     * Click continue button
     */
    public void clickContinueButton() {
        clickElement(continueButton);
    }
}
