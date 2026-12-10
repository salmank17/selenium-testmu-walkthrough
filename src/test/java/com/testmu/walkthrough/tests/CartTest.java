package com.testmu.walkthrough.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.testmu.walkthrough.base.BaseTest;

public class CartTest extends BaseTest {

    private static final String IPHONE = "route=product/product&product_id=40";
    private static final String CART = "route=checkout/cart";

    @Test
    public void emptyCartShowsEmptyMessage() {
        open(CART);
        Assert.assertTrue(driver.getPageSource().contains("Your shopping cart is empty!"));
    }

    @Test
    public void addedProductAppearsInCart() {
        open(IPHONE);
        waitVisible(By.id("button-cart")).click();
        waitVisible(By.cssSelector(".alert-success"));
        open(CART);
        Assert.assertTrue(
                waitVisible(By.xpath("//div[@id='content']//table//a[normalize-space()='iPhone']")).isDisplayed());
    }

    @Test
    public void cartPageHasCheckoutButton() {
        open(IPHONE);
        waitVisible(By.id("button-cart")).click();
        waitVisible(By.cssSelector(".alert-success"));
        open(CART);
        Assert.assertTrue(waitVisible(By.xpath("//a[normalize-space()='Checkout']")).isDisplayed());
    }
}
