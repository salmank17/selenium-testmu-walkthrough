package com.testmu.walkthrough.demo;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Single-file demo: run one Selenium test on the TestMu AI Cloud Grid.
 * Run it with:  mvn test -Dtest=SeleniumCloudDemo
 */
public class SeleniumCloudDemo {

    // 1. Credentials and hub URL
    String username = System.getenv("LT_USERNAME");
    String accessKey = System.getenv("LT_ACCESS_KEY");
    String hubUrl = "https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub";

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        if (username == null || accessKey == null) {
            throw new IllegalStateException("Set LT_USERNAME and LT_ACCESS_KEY first");
        }

        // 2. Selenium capabilities: browser, version and operating system
        ChromeOptions capabilities = new ChromeOptions();
        capabilities.setBrowserVersion("latest");

        HashMap<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("platformName", "Windows 11");
        ltOptions.put("build", "Selenium Cloud Demo");
        ltOptions.put("name", "Search a product and add it to the cart");
        ltOptions.put("video", true);
        ltOptions.put("network", true);
        ltOptions.put("console", true);
        capabilities.setCapability("LT:Options", ltOptions);

        driver = new RemoteWebDriver(new URL(hubUrl), capabilities);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // 3. Test logic: the browser steps and the checks
    @Test
    public void searchProductAndAddToCart() {
        driver.get("https://ecommerce-playground.lambdatest.io/index.php");

        // Search for a product
        driver.findElement(By.name("search")).sendKeys("iphone", Keys.ENTER);
        wait.until(ExpectedConditions.titleIs("Search - iphone"));

        // Open the first result
        WebElement firstResult = driver.findElement(By.cssSelector("#content .product-thumb h4 a"));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'})", firstResult);
        wait.until(ExpectedConditions.elementToBeClickable(firstResult)).click();
        Assert.assertEquals(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content h1"))).getText(),
                "iPhone");

        // Add it to the cart and check the confirmation
        wait.until(ExpectedConditions.elementToBeClickable(By.id("button-cart"))).click();
        String message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success"))).getText();
        Assert.assertTrue(message.contains("You have added iPhone"), "Unexpected message: " + message);

        // Check the product is in the cart
        driver.get("https://ecommerce-playground.lambdatest.io/index.php?route=checkout/cart");
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@id='content']//table//a[normalize-space()='iPhone']"))).isDisplayed());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (driver != null) {
            // Show passed or failed on the TestMu AI dashboard, then close the session
            ((JavascriptExecutor) driver).executeScript(
                    "lambda-status=" + (result.isSuccess() ? "passed" : "failed"));
            driver.quit();
        }
    }
}
