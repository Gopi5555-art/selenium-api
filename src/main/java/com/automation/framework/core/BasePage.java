package com.automation.framework.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Base class for all page objects with common methods
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Wait for element to be visible
     */
    public WebElement waitForElementVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait for element to be clickable
     */
    public WebElement waitForElementClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Click on an element with wait
     */
    public void clickElement(WebElement element) {
        waitForElementClickable(element).click();
    }

    /**
     * Send keys to an element
     */
    public void sendKeys(WebElement element, String text) {
        waitForElementVisibility(element).sendKeys(text);
    }

    /**
     * Get text from element
     */
    public String getText(WebElement element) {
        return waitForElementVisibility(element).getText();
    }

    /**
     * Clear text from element
     */
    public void clearElement(WebElement element) {
        waitForElementVisibility(element).clear();
    }

    /**
     * Navigate to URL
     */
    public void navigateToUrl(String url) {
        driver.navigate().to(url);
    }

    /**
     * Get current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Check if element is displayed
     */
    public boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Wait for URL to contain specific value
     */
    public void waitForUrlToContain(String urlPart) {
        wait.until(ExpectedConditions.urlContains(urlPart));
    }
}
