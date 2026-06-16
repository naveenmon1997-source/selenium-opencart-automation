package com.opencart.tests;

import com.opencart.base.BaseClass;
import com.opencart.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseClass {

    // Helper method — adds MacBook to cart
    public void addMacBookToCart() {
        driver.findElement(By.name("search")).sendKeys("MacBook");
        driver.findElement(By.cssSelector("button.btn-default[type='button']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".product-thumb")));
        driver.findElement(By.cssSelector(".product-thumb")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("button-cart")));
    }

    // Helper method — login
    public void login() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")));
        driver.findElement(By.id("input-email")).sendKeys(ConfigReader.EMAIL);
        driver.findElement(By.id("input-password")).sendKeys(ConfigReader.PASSWORD);
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        wait.until(ExpectedConditions.titleContains("My Account"));
    }

    // TC031 - Add single product to cart
    @Test(priority = 1, description = "TC031 - Add single product to cart")
    public void addSingleProductToCart() {
        addMacBookToCart();
        driver.findElement(By.id("button-cart")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".alert-success")));
        WebElement success = driver.findElement(By.cssSelector(".alert-success"));
        Assert.assertTrue(success.isDisplayed());
        System.out.println("TC031 PASSED - Product added to cart successfully");
    }

    // TC032 - Add product with quantity 2
    @Test(priority = 2, description = "TC032 - Add product with quantity 2")
    public void addProductWithQuantityTwo() {
        addMacBookToCart();
        WebElement qty = driver.findElement(By.id("input-quantity"));
        qty.clear();
        qty.sendKeys("2");
        driver.findElement(By.id("button-cart")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".alert-success")));
        WebElement success = driver.findElement(By.cssSelector(".alert-success"));
        Assert.assertTrue(success.isDisplayed());
        System.out.println("TC032 PASSED - Product added with quantity 2");
    }

 // TC036 - Remove product from cart
    @Test(priority = 3, description = "TC036 - Remove product from cart")
    public void removeProductFromCart() {
        addMacBookToCart();
        driver.findElement(By.id("button-cart")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".alert-success")));

        // Go to cart page directly
        driver.navigate().to(ConfigReader.BASE_URL + "index.php?route=checkout/cart");
        wait.until(ExpectedConditions.titleContains("Shopping Cart"));

        // Find all buttons in cart table and click the last one (Remove)
        java.util.List<WebElement> buttons = driver.findElements(
            By.xpath("//form[@id='form-checkout-cart']//button[@type='button']"));

        // Last button in each row is the remove button
        if (buttons.size() > 0) {
            buttons.get(buttons.size() - 1).click();
        }

        // Wait for either empty cart message or success alert
        wait.until(ExpectedConditions.or(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'shopping cart is empty')]")),
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert-success"))
        ));

        // Verify cart is empty
        driver.navigate().to(ConfigReader.BASE_URL + "index.php?route=checkout/cart");
        wait.until(ExpectedConditions.titleContains("Shopping Cart"));
        String pageSource = driver.getPageSource();
        Assert.assertTrue(
            pageSource.contains("shopping cart is empty") ||
            pageSource.contains("Your shopping cart is empty"),
            "TC036 FAILED - Cart was not emptied");
        System.out.println("TC036 PASSED - Product removed from cart");
    }

    // TC037 - Update product quantity in cart
    @Test(priority = 4, description = "TC037 - Update product quantity in cart")
    public void updateCartQuantity() {
        addMacBookToCart();
        driver.findElement(By.id("button-cart")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".alert-success")));
        // Go to cart page
        driver.navigate().to(ConfigReader.BASE_URL + "index.php?route=checkout/cart");
        wait.until(ExpectedConditions.titleContains("Shopping Cart"));
        // Update quantity to 3
        WebElement qtyField = driver.findElement(
            By.xpath("//input[contains(@name,'quantity')]"));
        qtyField.clear();
        qtyField.sendKeys("3");
        driver.findElement(
            By.xpath("//button[@data-original-title='Update']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".alert-success")));
        WebElement success = driver.findElement(By.cssSelector(".alert-success"));
        Assert.assertTrue(success.isDisplayed());
        System.out.println("TC037 PASSED - Cart quantity updated to 3");
    }

    // TC038 - Verify cart icon count updates
    @Test(priority = 5, description = "TC038 - Cart icon count updates after adding product")
    public void cartIconCountUpdates() {
        addMacBookToCart();
        driver.findElement(By.id("button-cart")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".alert-success")));
        WebElement cartBtn = driver.findElement(By.id("cart-total"));
        String cartText = cartBtn.getText();
        Assert.assertFalse(cartText.contains("0 item(s)"));
        System.out.println("TC038 PASSED - Cart icon count updated: " + cartText);
    }
}