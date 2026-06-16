package com.opencart.tests;

import com.opencart.base.BaseClass;
import com.opencart.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass {

    // TC011 - Login with valid credentials
    @Test(priority = 1, description = "TC011 - Login with valid credentials")
    public void validLogin() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")));
        driver.findElement(By.id("input-email")).sendKeys(ConfigReader.EMAIL);
        driver.findElement(By.id("input-password")).sendKeys(ConfigReader.PASSWORD);
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        wait.until(ExpectedConditions.titleContains("My Account"));
        Assert.assertTrue(driver.getTitle().contains("My Account"));
        System.out.println("TC011 PASSED - Valid login successful");
    }

    // TC012 - Login with invalid password
    @Test(priority = 2, description = "TC012 - Login with invalid password")
    public void invalidPassword() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")));
        driver.findElement(By.id("input-email")).sendKeys(ConfigReader.EMAIL);
        driver.findElement(By.id("input-password")).sendKeys("WrongPass@999");
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(@class,'alert-danger')]")));
        WebElement error = driver.findElement(
            By.xpath("//div[contains(@class,'alert-danger')]"));
        Assert.assertTrue(error.isDisplayed());
        System.out.println("TC012 PASSED - Invalid password error displayed");
    }

    // TC013 - Login with unregistered email
    @Test(priority = 3, description = "TC013 - Login with unregistered email")
    public void unregisteredEmail() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")));
        driver.findElement(By.id("input-email")).sendKeys("notexist@test.com");
        driver.findElement(By.id("input-password")).sendKeys("Test@1234");
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(@class,'alert-danger')]")));
        WebElement error = driver.findElement(
            By.xpath("//div[contains(@class,'alert-danger')]"));
        Assert.assertTrue(error.isDisplayed());
        System.out.println("TC013 PASSED - Unregistered email error displayed");
    }

    // TC014 - Login with empty fields
    @Test(priority = 4, description = "TC014 - Login with empty fields")
    public void emptyFields() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("input[value='Login']")));
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(@class,'alert-danger')]")));
        WebElement error = driver.findElement(
            By.xpath("//div[contains(@class,'alert-danger')]"));
        Assert.assertTrue(error.isDisplayed());
        System.out.println("TC014 PASSED - Empty fields error displayed");
    }

    // TC017 - Logout functionality
    @Test(priority = 5, description = "TC017 - Logout functionality")
    public void logoutTest() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")));
        driver.findElement(By.id("input-email")).sendKeys(ConfigReader.EMAIL);
        driver.findElement(By.id("input-password")).sendKeys(ConfigReader.PASSWORD);
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        wait.until(ExpectedConditions.titleContains("My Account"));
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Logout")).click();
        wait.until(ExpectedConditions.titleContains("Account Logout"));
        Assert.assertTrue(driver.getTitle().contains("Account Logout"));
        System.out.println("TC017 PASSED - Logout successful");
    }
}