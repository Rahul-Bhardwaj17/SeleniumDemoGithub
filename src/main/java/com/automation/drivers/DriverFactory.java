package com.automation.drivers;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.automation.config.ConfigReader;

/**
 * Factory that supports both local browser execution and Selenium Grid
 * execution through RemoteWebDriver.
 */
public class DriverFactory {
    public static WebDriver createDriver(String browser) {
        String executionMode = ConfigReader.get("execution.mode");
        String targetBrowser = System.getProperty("browser", browser);

        if (targetBrowser == null || targetBrowser.isBlank()) {
            targetBrowser = "chrome";
        }

        if (isRemoteExecution(executionMode)) {
            return createRemoteDriver(targetBrowser);
        }

        return createLocalDriver(targetBrowser);
    }

    private static WebDriver createLocalDriver(String browserName) {
        switch (browserName.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver();
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver(buildChromeOptions());
        }
    }

    private static WebDriver createRemoteDriver(String browserName) {
        try {
            URL gridUrl = new URL(resolveGridUrl());
            switch (browserName.toLowerCase()) {
                case "firefox":
                    return new RemoteWebDriver(gridUrl, buildFirefoxOptions());
                case "chrome":
                default:
                    return new RemoteWebDriver(gridUrl, buildChromeOptions());
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Selenium Grid URL: " + ConfigReader.get("grid.url"), e);
        }
    }

    private static boolean isRemoteExecution(String executionMode) {
        return "remote".equalsIgnoreCase(executionMode) || "grid".equalsIgnoreCase(executionMode);
    }

    private static String resolveGridUrl() {
        String configuredGridUrl = ConfigReader.get("grid.url");

        if (configuredGridUrl == null || configuredGridUrl.isBlank()) {
            throw new IllegalStateException("grid.url is not configured for remote execution.");
        }

        String trimmedGridUrl = configuredGridUrl.trim();

        // Selenium Grid 3 typically expects requests on /wd/hub. Keep support
        // flexible so Grid 3 and Grid 4 can both be used from the same framework.
        if (!trimmedGridUrl.endsWith("/wd/hub")
                && !trimmedGridUrl.endsWith("/wd/hub/")
                && !trimmedGridUrl.endsWith("/")) {
            return trimmedGridUrl + "/wd/hub";
        }

        if (trimmedGridUrl.endsWith("/")) {
            return trimmedGridUrl.substring(0, trimmedGridUrl.length() - 1);
        }

        return trimmedGridUrl;
    }

    private static ChromeOptions buildChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        if (isHeadlessEnabled()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-dev-shm-usage"); 
        options.addArguments("--no-sandbox");
        return options;
    }

    private static FirefoxOptions buildFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        if (isHeadlessEnabled()) {
            options.addArguments("-headless");
        }
        return options;
    }

    private static boolean isHeadlessEnabled() {
        return Boolean.parseBoolean(ConfigReader.get("headless"));
    }
}
