package com.automation.framework.pages;

import com.automation.framework.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

/**
 * Products Page Object Model
 */
public class ProductsPage extends BasePage {

    @FindBy(xpath = "//span[@class='title']")
    private WebElement pageTitle;

    @FindBy(xpath = "//div[@class='inventory_item']")
    private List<WebElement> productList;

    @FindBy(xpath = "//div[@class='inventory_item_price']")
    private List<WebElement> productPrices;

    @FindBy(xpath = "//button[contains(text(), 'Add to cart')]")
    private List<WebElement> addToCartButtons;

    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    private WebElement cartLink;

    @FindBy(xpath = "//div[@class='inventory_item_name ']")
    private List<WebElement> productNames;

    public ProductsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if products page is displayed
     */
    public boolean isProductsPageDisplayed() {
        return isElementDisplayed(pageTitle) && getText(pageTitle).equals("Products");
    }

    /**
     * Get number of products
     */
    public int getProductCount() {
        return productList.size();
    }

    /**
     * Add most expensive products to cart
     */
    public void addMostExpensiveProductsToCart(int count) {
        List<WebElement> prices = productPrices;
        
        // Extract prices and find highest indices
        double[] priceValues = new double[prices.size()];
        for (int i = 0; i < prices.size(); i++) {
            String priceText = prices.get(i).getText().replace("$", "").trim();
            priceValues[i] = Double.parseDouble(priceText);
        }

        // Find indices of top N expensive products
        for (int i = 0; i < count && i < addToCartButtons.size(); i++) {
            int maxIndex = 0;
            double maxPrice = -1;
            
            for (int j = 0; j < priceValues.length; j++) {
                if (priceValues[j] > maxPrice) {
                    maxPrice = priceValues[j];
                    maxIndex = j;
                }
            }
            
            addToCartButtons.get(maxIndex).click();
            priceValues[maxIndex] = -1; // Mark as used
        }
    }

    /**
     * Click on cart link
     */
    public void clickCartLink() {
        clickElement(cartLink);
    }
}
