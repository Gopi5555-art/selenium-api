package com.automation.framework.pages;

import com.automation.framework.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Checkout Step Two Page Object Model
 */
public class CheckoutStepTwoPage extends BasePage {

    @FindBy(xpath = "//span[@class='title']")
    private WebElement pageTitle;

    @FindBy(xpath = "//div[@class='summary_subtotal_label']")
    private WebElement subtotalLabel;

    @FindBy(xpath = "//div[@class='summary_tax_label']")
    private WebElement taxLabel;

    @FindBy(xpath = "//div[@class='summary_total_label']")
    private WebElement totalLabel;

    @FindBy(id = "finish")
    private WebElement finishButton;

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if checkout step two page is displayed
     */
    public boolean isCheckoutStepTwoPageDisplayed() {
        try {
            return isElementDisplayed(pageTitle) && getText(pageTitle).equals("Checkout: Overview");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get subtotal amount
     */
    public String getSubtotalAmount() {
        return getText(subtotalLabel);
    }

    /**
     * Get tax amount
     */
    public String getTaxAmount() {
        return getText(taxLabel);
    }

    /**
     * Get total amount
     */
    public String getTotalAmount() {
        return getText(totalLabel);
    }

    /**
     * Click finish button
     */
    public void clickFinishButton() {
        clickElement(finishButton);
    }
}
