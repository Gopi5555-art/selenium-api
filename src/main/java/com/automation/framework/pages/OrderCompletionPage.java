package com.automation.framework.pages;

import com.automation.framework.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Order Completion Page Object Model
 */
public class OrderCompletionPage extends BasePage {

    @FindBy(xpath = "//span[@class='title']")
    private WebElement pageTitle;

    @FindBy(xpath = "//h2[@class='complete-header']")
    private WebElement completionMessage;

    @FindBy(xpath = "//div[@class='complete-text']")
    private WebElement orderMessage;

    public OrderCompletionPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if order completion page is displayed
     */
    public boolean isOrderCompletionPageDisplayed() {
        return isElementDisplayed(pageTitle) && getText(pageTitle).equals("Checkout: Complete!");
    }

    /**
     * Get completion message
     */
    public String getCompletionMessage() {
        try {
            return getText(completionMessage);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Get order message
     */
    public String getOrderMessage() {
        try {
            return getText(orderMessage);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Check if both success messages are present
     */
    public boolean areSuccessMessagesPresent() {
        String message = getCompletionMessage();
        String orderMsg = getOrderMessage();
        
        return message.toLowerCase().contains("thank you") && 
               orderMsg.toLowerCase().contains("dispatch");
    }
}
