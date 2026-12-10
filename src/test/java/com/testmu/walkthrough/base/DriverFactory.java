package com.testmu.walkthrough.base;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/** The only place that knows where the browser runs. Tests never touch this. */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create(String testName) {
        ChromeOptions capabilities = new ChromeOptions();

        String hub = "https://" + Credentials.username() + ":" + Credentials.accessKey()
                + "@hub.lambdatest.com/wd/hub";
        try {
            return new RemoteWebDriver(new URL(hub), capabilities);
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Invalid hub URL", e);
        }
    }
}
