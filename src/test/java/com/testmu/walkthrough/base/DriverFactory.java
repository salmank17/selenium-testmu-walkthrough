package com.testmu.walkthrough.base;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/** The only place that knows where the browser runs. Tests never touch this. */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create(String testName) {
        ChromeOptions capabilities = new ChromeOptions();
        capabilities.setBrowserVersion("latest");

        HashMap<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("build", System.getenv().getOrDefault("BUILD_NAME", "ps-walkthrough"));
        ltOptions.put("name", testName);
        ltOptions.put("platformName", "Windows 11");
        ltOptions.put("video", true);
        ltOptions.put("network", true);
        ltOptions.put("console", true);
        capabilities.setCapability("LT:Options", ltOptions);

        String hub = "https://" + Credentials.username() + ":" + Credentials.accessKey()
                + "@hub.lambdatest.com/wd/hub";
        try {
            return new RemoteWebDriver(new URL(hub), capabilities);
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Invalid hub URL", e);
        }
    }
}
