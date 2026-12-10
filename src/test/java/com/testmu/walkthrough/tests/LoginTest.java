package com.testmu.walkthrough.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.testmu.walkthrough.base.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    public void loginPageHasEmailAndPasswordFields() {
        open("route=account/login");
        Assert.assertTrue(waitVisible(By.id("input-email")).isDisplayed());
        Assert.assertTrue(waitVisible(By.id("input-password")).isDisplayed());
    }

    @Test
    public void invalidLoginShowsWarning() {
        open("route=account/login");
        waitVisible(By.id("input-email")).sendKeys("nobody@example.com");
        waitVisible(By.id("input-password")).sendKeys("not-a-real-password");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
        Assert.assertTrue(waitVisible(By.cssSelector(".alert-danger")).getText().contains("No match"));
    }

    @Test
    public void registerPageLoads() {
        open("route=account/register");
        Assert.assertEquals(driver.getTitle(), "Register Account");
    }
}
