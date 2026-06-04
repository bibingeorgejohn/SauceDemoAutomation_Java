package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    // Locators
    private final By pageTitle = By.cssSelector(".title");
    private final By shoppingCartBadge = By.className("shopping_cart_badge");
    private final By shoppingCartLink = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitleText() {
        return getText(pageTitle);
    }

    public boolean isPageTitleDisplayed() {
        return isDisplayed(pageTitle);
    }

    /**
     * Add a product to the cart using its display name.
     * Uses a dynamic XPath to locate the correct inventory item and click its "Add to cart" button.
     */
    public void addProductToCart(String productName) {
        String xpath = String.format("//div[@class='inventory_item' and .//div[contains(@class, 'inventory_item_name') and text()='%s']]//button", productName);
        click(By.xpath(xpath));
    }

    /**
     * Remove a product from the cart using its display name.
     */
    public void removeProductFromCart(String productName) {
        String xpath = String.format("//div[@class='inventory_item' and .//div[contains(@class, 'inventory_item_name') and text()='%s']]//button", productName);
        click(By.xpath(xpath));
    }

    public String getCartBadgeCount() {
        return getText(shoppingCartBadge);
    }

    public boolean isCartBadgeDisplayed() {
        return isDisplayed(shoppingCartBadge);
    }

    public CartPage clickCart() {
        click(shoppingCartLink);
        return new CartPage(driver);
    }
}
