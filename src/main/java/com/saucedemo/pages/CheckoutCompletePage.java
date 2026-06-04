package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

    // Locators
    private final By completeHeader = By.className("complete-header");
    private final By backHomeButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public String getCompleteHeaderFieldText() {
        return getText(completeHeader);
    }

    public boolean isCompleteHeaderDisplayed() {
        return isDisplayed(completeHeader);
    }

    public InventoryPage clickBackHome() {
        click(backHomeButton);
        return new InventoryPage(driver);
    }
}
