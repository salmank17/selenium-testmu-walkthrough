package com.testmu.walkthrough.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.testmu.walkthrough.base.BaseTest;

public class SearchTest extends BaseTest {

    private void searchFor(String term) {
        open("");
        WebElement box = waitVisible(By.name("search"));
        box.sendKeys(term, Keys.ENTER);
    }

    @Test
    public void searchForIphoneReturnsProducts() {
        searchFor("iphone");
        Assert.assertEquals(driver.getTitle(), "Search - iphone");
        Assert.assertFalse(driver.findElements(By.cssSelector(".product-thumb")).isEmpty(),
                "Expected at least one product for 'iphone'");
    }

    @Test
    public void searchForUnknownProductShowsNoResultsMessage() {
        searchFor("zzzqqqxxx");
        Assert.assertTrue(
                driver.getPageSource().contains("There is no product that matches the search criteria."));
    }

    @Test
    public void searchForImacFindsImacProduct() {
        searchFor("imac");
        Assert.assertTrue(waitVisible(By.cssSelector(".product-thumb")).getText().toLowerCase().contains("imac"));
    }
}
