package com.saucedemo.tests;

import com.saucedemo.pages.*;
import com.saucedemo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ShoppingTests extends BaseTest {

    @Test(description = "Verify end-to-end shopping flow including price calculation and order submission")
    public void testSuccessfulPurchaseE2E() {
        LoginPage loginPage = new LoginPage(getDriver());
        
        // 1. Log in
        InventoryPage inventoryPage = loginPage.login(
                ConfigReader.getStandardUsername(),
                ConfigReader.getPassword()
        );
        Assert.assertTrue(inventoryPage.isHeaderTitleDisplayed(), "Failed to reach inventory page");

        // 2. Add products to cart
        String firstProduct = "Sauce Labs Backpack";
        String secondProduct = "Sauce Labs Bolt T-Shirt";
        
        inventoryPage.addProductToCart(firstProduct);
        inventoryPage.addProductToCart(secondProduct);

        // 3. Verify cart badge count
        Assert.assertTrue(inventoryPage.isCartBadgeDisplayed(), "Cart badge is not visible");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "2", "Cart badge count is incorrect");

        // 4. Click cart and verify contents
        CartPage cartPage = inventoryPage.clickCart();
        Assert.assertTrue(cartPage.getHeaderTitleText().equalsIgnoreCase("Your Cart"), 
                "Wrong page header on Cart Page: " + cartPage.getHeaderTitleText());
        Assert.assertTrue(cartPage.isProductInCart(firstProduct), "First product missing from cart");
        Assert.assertTrue(cartPage.isProductInCart(secondProduct), "Second product missing from cart");

        // 5. Navigate to Checkout Step One
        CheckoutStepOnePage stepOnePage = cartPage.clickCheckout();
        Assert.assertTrue(stepOnePage.getHeaderTitleText().contains("Checkout: Your Info"), 
                "Wrong page header on Checkout Step One");

        // 6. Enter Shipping Info
        CheckoutStepTwoPage stepTwoPage = stepOnePage.enterCheckoutInformation("John", "Doe", "94111");
        Assert.assertTrue(stepTwoPage.getHeaderTitleText().contains("Checkout: Overview"), 
                "Wrong page header on Checkout Step Two");

        // 7. Verify Pricing Calculation (Backpack = $29.99, Bolt T-Shirt = $15.99)
        double expectedSubtotal = 29.99 + 15.99;
        double actualSubtotal = stepTwoPage.getItemSubtotal();
        double tax = stepTwoPage.getTax();
        double actualTotal = stepTwoPage.getTotalPrice();

        Assert.assertEquals(actualSubtotal, expectedSubtotal, 0.001, "Item subtotal calculation mismatch");
        Assert.assertEquals(actualTotal, expectedSubtotal + tax, 0.001, "Total price (subtotal + tax) mismatch");

        // 8. Submit Order
        CheckoutCompletePage completePage = stepTwoPage.clickFinish();
        Assert.assertTrue(completePage.getCurrentUrl().contains("/checkout-complete.html"), 
                "Order completion URL mismatch");
        Assert.assertTrue(completePage.isCompleteHeaderDisplayed(), 
                "Order complete header not displayed");
        Assert.assertEquals(completePage.getCompleteHeaderFieldText(), "Thank you for your order!", 
                "Order completion header text mismatch");

        // 9. Go back home and verify return to shop
        InventoryPage homePage = completePage.clickBackHome();
        Assert.assertTrue(homePage.getCurrentUrl().contains("/inventory.html"), 
                "Return home URL mismatch");
    }
}
