package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutStepTwoPage extends BasePage {

    // Locators
    private final By itemTotalLabel = By.className("summary_subtotal_label");
    private final By taxLabel = By.className("summary_tax_label");
    private final By totalLabel = By.className("summary_total_label");
    private final By finishButton = By.id("finish");
    private final By cancelButton = By.id("cancel");

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public String getItemSubtotalText() {
        return getText(itemTotalLabel);
    }

    public double getItemSubtotal() {
        String text = getItemSubtotalText(); // "Item total: $29.99"
        return parsePrice(text);
    }

    public double getTax() {
        String text = getText(taxLabel); // "Tax: $2.40"
        return parsePrice(text);
    }

    public double getTotalPrice() {
        String text = getText(totalLabel); // "Total: $32.39"
        return parsePrice(text);
    }

    private double parsePrice(String text) {
        // Find the index of '$' and parse everything after it
        int dollarIndex = text.indexOf("$");
        if (dollarIndex != -1) {
            return Double.parseDouble(text.substring(dollarIndex + 1));
        }
        return 0.0;
    }

    public CheckoutCompletePage clickFinish() {
        click(finishButton);
        return new CheckoutCompletePage(driver);
    }

    public InventoryPage clickCancel() {
        click(cancelButton);
        return new InventoryPage(driver);
    }
}
