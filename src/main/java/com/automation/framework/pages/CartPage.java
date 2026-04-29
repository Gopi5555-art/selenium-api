package com.automation.framework.pages;

import com.automation.framework.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

/**
 * Cart Page Object Model
 */
public class CartPage extends BasePage {

    @FindBy(xpath = "//span[@class='title']")
    private WebElement pageTitle;

    @FindBy(xpath = "//div[@class='cart_item']")
    private List<WebElement> cartItems;

    @FindBy(xpath = "//div[@class='inventory_item_name']")
    private List<WebElement> cartItemNames;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if cart page is displayed
     */
    public boolean isCartPageDisplayed() {
        return isElementDisplayed(pageTitle) && getText(pageTitle).equals("Your Cart");
    }

    /**
     * Get number of items in cart
     */
    public int getCartItemCount() {
        return cartItems.size();
    }

    /**
     * Check if product is in cart by name
     */
    public boolean isProductInCart(String productName) {
        for (WebElement itemName : cartItemNames) {
            if (itemName.getText().contains(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Click checkout button
     */
    public void clickCheckoutButton() {
        clickElement(checkoutButton);
    }
}
