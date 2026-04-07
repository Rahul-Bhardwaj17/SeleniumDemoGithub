package com.automation.base;

import java.time.Duration;
import java.util.logging.Logger;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.automation.config.ConfigReader;
import com.automation.drivers.DriverFactory;
import com.automation.drivers.DriverManager;

public class BaseTest {

    private static final Logger log = Logger.getLogger(BaseTest.class.getName());
    protected WebDriver driver;

    @Parameters({ "browser" })
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional String browser) {
        String configuredBrowser = ConfigReader.get("browser"); // chrome
        String executionMode = ConfigReader.get("execution.mode");
        String targetBrowser = (browser != null && !browser.isBlank())
                ? browser
                : configuredBrowser;
        if (targetBrowser == null || targetBrowser.isBlank()) {
            targetBrowser = "chrome";
        }
        System.setProperty("browser", targetBrowser);
        log.info("Setting up driver for browser: " + targetBrowser + " | execution.mode=" + executionMode);

        driver = DriverFactory.createDriver(targetBrowser);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        DriverManager.setDriver(driver);

        log.info("Driver initialized on thread: " + Thread.currentThread().getId());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        log.info("Tearing down: " + result.getName());
        DriverManager.quitDriver();
    }

    public WebDriver getDriver() {
        return DriverManager.getDriver();
    }
}
