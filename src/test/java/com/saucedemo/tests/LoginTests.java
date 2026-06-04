package com.saucedemo.tests;

import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(description = "Verify standard user can login successfully")
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        
        InventoryPage inventoryPage = loginPage.login(
                ConfigReader.getStandardUsername(),
                ConfigReader.getPassword()
        );

        Assert.assertTrue(inventoryPage.getCurrentUrl().contains("/inventory.html"), 
                "Navigation to inventory page failed");
        Assert.assertTrue(inventoryPage.isHeaderTitleDisplayed(), 
                "Inventory page title was not displayed");
        Assert.assertEquals(inventoryPage.getHeaderTitleText(), "Products", 
                "Inventory page header mismatch");
    }

    @Test(description = "Verify error is shown for invalid credentials")
    public void testInvalidLoginCredentials() {
        LoginPage loginPage = new LoginPage(getDriver());
        
        loginPage.login(
                ConfigReader.getInvalidUsername(),
                ConfigReader.getInvalidPassword()
        );

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message was not displayed for invalid login");
        Assert.assertTrue(loginPage.getErrorMessageText().contains("Username and password do not match any user in this service"), 
                "Wrong error message text: " + loginPage.getErrorMessageText());
    }

    @Test(description = "Verify locked out user receives correct error message")
    public void testLockedOutUserLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        
        loginPage.login(
                ConfigReader.getLockedOutUsername(),
                ConfigReader.getPassword()
        );

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message was not displayed for locked out user");
        Assert.assertTrue(loginPage.getErrorMessageText().contains("Sorry, this user has been locked out."), 
                "Wrong error message text: " + loginPage.getErrorMessageText());
    }
}
