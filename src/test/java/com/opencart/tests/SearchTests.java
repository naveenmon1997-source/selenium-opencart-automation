package com.opencart.tests;

import com.opencart.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTests extends BaseClass {

    // TC021 - Search with valid product name
    @Test(priority = 1, description = "TC021 - Search with valid product name")
    public void validSearch() {
        driver.findElement(By.name("search")).sendKeys("MacBook");
        driver.findElement(By.cssSelector("button.btn-default[type='button']")).click();
        wait.until(ExpectedConditions.titleContains("Search"));
        WebElement result = driver.findElement(By.cssSelector(".product-thumb"));
        Assert.assertTrue(result.isDisplayed());
        System.out.println("TC021 PASSED - Valid search returned results");
    }

    // TC022 - Search with partial product name
    @Test(priority = 2, description = "TC022 - Search with partial product name")
    public void partialSearch() {
        driver.findElement(By.name("search")).sendKeys("Mac");
        driver.findElement(By.cssSelector("button.btn-default[type='button']")).click();
        wait.until(ExpectedConditions.titleContains("Search"));
        WebElement result = driver.findElement(By.cssSelector(".product-thumb"));
        Assert.assertTrue(result.isDisplayed());
        System.out.println("TC022 PASSED - Partial search returned results");
    }

    // TC023 - Search with non-existent product
    @Test(priority = 3, description = "TC023 - Search with non-existent product")
    public void noResultSearch() {
        driver.findElement(By.name("search")).sendKeys("xyzabc123");
        driver.findElement(By.cssSelector("button.btn-default[type='button']")).click();
        wait.until(ExpectedConditions.titleContains("Search"));
        WebElement noResult = driver.findElement(
            By.xpath("//p[contains(text(),'There is no product')]"));
        Assert.assertTrue(noResult.isDisplayed());
        System.out.println("TC023 PASSED - No results message displayed");
    }

    // TC024 - Search with empty keyword
    @Test(priority = 4, description = "TC024 - Search with empty keyword")
    public void emptySearch() {
        driver.findElement(By.name("search")).clear();
        driver.findElement(By.cssSelector("button.btn-default[type='button']")).click();
        wait.until(ExpectedConditions.titleContains("Search"));
        WebElement noResult = driver.findElement(
            By.xpath("//p[contains(text(),'There is no product')]"));
        Assert.assertTrue(noResult.isDisplayed());
        System.out.println("TC024 PASSED - Empty search handled correctly");
    }

    // TC028 - Search with uppercase keyword
    @Test(priority = 5, description = "TC028 - Search is case insensitive")
    public void uppercaseSearch() {
        driver.findElement(By.name("search")).sendKeys("MACBOOK");
        driver.findElement(By.cssSelector("button.btn-default[type='button']")).click();
        wait.until(ExpectedConditions.titleContains("Search"));
        WebElement result = driver.findElement(By.cssSelector(".product-thumb"));
        Assert.assertTrue(result.isDisplayed());
        System.out.println("TC028 PASSED - Uppercase search returned results");
    }
}