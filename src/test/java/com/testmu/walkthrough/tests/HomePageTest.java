package com.testmu.walkthrough.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.testmu.walkthrough.base.BaseTest;

public class HomePageTest extends BaseTest {

    @Test
    public void homePageHasStoreTitle() {
        open("");
        Assert.assertEquals(driver.getTitle(), "Your Store");
    }

    @Test
    public void searchBoxIsVisibleOnHomePage() {
        open("");
        Assert.assertTrue(waitVisible(By.name("search")).isDisplayed());
    }

    @Test
    public void loginPageIsReachableFromHomePage() {
        open("");
        open("route=account/login");
        Assert.assertEquals(driver.getTitle(), "Account Login");
    }
}
