package com.testmu.walkthrough.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.testmu.walkthrough.base.BaseTest;

public class ProductTest extends BaseTest {

    private static final String IPHONE = "route=product/product&product_id=40";

    @Test
    public void productPageShowsNameAndPrice() {
        open(IPHONE);
        Assert.assertEquals(waitVisible(By.cssSelector("#content h1")).getText(), "iPhone");
        Assert.assertFalse(driver.findElements(By.cssSelector(".price-new")).isEmpty(), "Price is missing");
    }

    @Test
    public void productPageOffersAddToCart() {
        open(IPHONE);
        Assert.assertTrue(waitVisible(By.id("button-cart")).isEnabled());
    }

    @Test
    public void addingToCartShowsConfirmation() {
        open(IPHONE);
        waitVisible(By.id("button-cart")).click();
        Assert.assertTrue(waitVisible(By.cssSelector(".alert-success")).getText().contains("added"),
                "Expected an 'added to cart' confirmation");
    }
}
