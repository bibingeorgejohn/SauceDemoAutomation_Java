package com.saucedemo.examples;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PlaywrightDemoTest {

    @Test(description = "Verify SauceDemo login using Microsoft Playwright (Modern Alternative)")
    public void testPlaywrightLogin() {
        // Initialize Playwright and launch Chrome in headless mode
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(true)
            );
            Page page = browser.newPage();
            
            // Navigate to SauceDemo
            page.navigate("https://www.saucedemo.com");
            Assert.assertEquals(page.title(), "Swag Labs");

            // Interact with fields using Playwright CSS selectors
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            // Verify navigation and page header
            Assert.assertTrue(page.url().contains("/inventory.html"), "Playwright login redirection failed");
            Locator titleLocator = page.locator(".title");
            Assert.assertTrue(titleLocator.isVisible(), "Products title not visible");
            Assert.assertEquals(titleLocator.textContent(), "Products", "Title mismatch on inventory page");

            // Teardown
            browser.close();
        }
    }
}
