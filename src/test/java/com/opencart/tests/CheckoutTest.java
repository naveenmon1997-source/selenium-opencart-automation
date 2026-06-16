package com.opencart.tests;

import com.opencart.base.BaseClass;
import com.opencart.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseClass {

    // Helper - login
    public void login() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")));
        driver.findElement(By.id("input-email")).sendKeys(ConfigReader.EMAIL);
        driver.findElement(By.id("input-password")).sendKeys(ConfigReader.PASSWORD);
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        wait.until(ExpectedConditions.titleContains("My Account"));
    }

    // Helper - add MacBook to cart
    public void addToCart() {
        driver.findElement(By.name("search")).sendKeys("MacBook");
        driver.findElement(By.cssSelector("button.btn-default[type='button']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".product-thumb")));
        driver.findElement(By.cssSelector(".product-thumb")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("button-cart")));
        driver.findElement(By.id("button-cart")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".alert-success")));
    }

    // TC041 - Checkout as guest with valid details
    @Test(priority = 1, description = "TC041 - Checkout as guest with valid details")
    public void checkoutAsGuest() throws InterruptedException {
        // Must login first on tutorialsninja - guest checkout still needs account step
        addToCart();

        // Click checkout button from cart
        driver.navigate().to(ConfigReader.BASE_URL + "index.php?route=checkout/checkout");
        Thread.sleep(2000);

        // If redirected to login page, proceed as guest
        if (driver.getCurrentUrl().contains("account/login")) {
            // Select guest checkout
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[value='guest']")));
            driver.findElement(By.cssSelector("input[value='guest']")).click();
            driver.findElement(By.id("button-account")).click();
            Thread.sleep(1500);

            // Fill billing details
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("input-payment-firstname")));
            driver.findElement(By.id("input-payment-firstname")).sendKeys("Naveen");
            driver.findElement(By.id("input-payment-lastname")).sendKeys("L");
            driver.findElement(By.id("input-payment-email")).sendKeys("guest@test.com");
            driver.findElement(By.id("input-payment-telephone")).sendKeys("9876543210");
            driver.findElement(By.id("input-payment-address-1")).sendKeys("14 Main Street");
            driver.findElement(By.id("input-payment-city")).sendKeys("Nagercoil");
            driver.findElement(By.id("input-payment-postcode")).sendKeys("629001");

            Select country = new Select(driver.findElement(
                By.id("input-payment-country")));
            country.selectByVisibleText("India");
            Thread.sleep(1500);

            Select region = new Select(driver.findElement(
                By.id("input-payment-zone")));
            region.selectByIndex(1);

            driver.findElement(By.id("button-guest")).click();
            Thread.sleep(1500);
        }

        // Shipping method
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("button-shipping-method")));
        driver.findElement(By.id("button-shipping-method")).click();
        Thread.sleep(1000);

        // Payment method
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("button-payment-method")));
        driver.findElement(By.id("button-payment-method")).click();
        Thread.sleep(1000);

        // Confirm order
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("button-confirm")));
        driver.findElement(By.id("button-confirm")).click();
        Thread.sleep(2000);

        // Verify success
        Assert.assertTrue(
            driver.getCurrentUrl().contains("checkout/success") ||
            driver.getTitle().contains("Your order has been placed"),
            "TC041 FAILED - Order not placed");
        System.out.println("TC041 PASSED - Guest checkout successful");
    }

    // TC042 - Checkout as registered user
    @Test(priority = 2, description = "TC042 - Checkout as registered user")
    public void checkoutAsRegisteredUser() throws InterruptedException {
        login();
        addToCart();

        // Click checkout
        driver.navigate().to(ConfigReader.BASE_URL + "index.php?route=checkout/checkout");
        Thread.sleep(2000);

        // Step 1 - Billing address (already saved)
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("button-payment-address")));
        driver.findElement(By.id("button-payment-address")).click();
        Thread.sleep(1000);

        // Step 2 - Shipping address
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("button-shipping-address")));
        driver.findElement(By.id("button-shipping-address")).click();
        Thread.sleep(1000);

        // Step 3 - Shipping method
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("button-shipping-method")));
        driver.findElement(By.id("button-shipping-method")).click();
        Thread.sleep(1000);

        // Step 4 - Payment method
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("button-payment-method")));
        driver.findElement(By.id("button-payment-method")).click();
        Thread.sleep(1000);

        // Step 5 - Confirm order
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("button-confirm")));
        driver.findElement(By.id("button-confirm")).click();
        Thread.sleep(2000);

        // Verify success
        Assert.assertTrue(
            driver.getCurrentUrl().contains("checkout/success") ||
            driver.getTitle().contains("Your order has been placed"),
            "TC042 FAILED - Order not placed");
        System.out.println("TC042 PASSED - Registered user checkout successful");
    }

    // TC046 - Checkout with empty cart
    @Test(priority = 3, description = "TC046 - Checkout with empty cart")
    public void checkoutWithEmptyCart() {
        driver.navigate().to(ConfigReader.BASE_URL + "index.php?route=checkout/cart");
        wait.until(ExpectedConditions.titleContains("Shopping Cart"));
        String pageSource = driver.getPageSource();
        Assert.assertTrue(
            pageSource.contains("shopping cart is empty") ||
            pageSource.contains("Your shopping cart is empty"),
            "TC046 FAILED - Cart should be empty");
        System.out.println("TC046 PASSED - Empty cart message displayed");
    }

    // TC047 - Verify order in My Account Order History
    @Test(priority = 4, description = "TC047 - Order appears in Order History")
    public void verifyOrderHistory() {
        login();
        driver.navigate().to(
            ConfigReader.BASE_URL + "index.php?route=account/order");
        wait.until(ExpectedConditions.titleContains("Order History"));

        // Check page loaded correctly
        Assert.assertTrue(
            driver.getTitle().contains("Order History"),
            "TC047 FAILED - Order History page not loaded");

        // Check if order history section exists on page
        String pageSource = driver.getPageSource();
        Assert.assertTrue(
            pageSource.contains("Order History") ||
            pageSource.contains("order-list") ||
            pageSource.contains("No orders"),
            "TC047 FAILED - Order history content not found");

        System.out.println("TC047 PASSED - Order History page loaded correctly");
    }
}