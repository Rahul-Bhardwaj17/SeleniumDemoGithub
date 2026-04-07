package com.automation.tests.stepDefinitions;

import java.time.Duration;
import java.util.logging.Logger;

import org.openqa.selenium.WebDriver;

import com.automation.config.ConfigReader;
import com.automation.drivers.DriverFactory;
import com.automation.drivers.DriverManager;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    private static final Logger log = Logger.getLogger(Hooks.class.getName());

    @Before
    public void setUp(Scenario scenario) {
        String targetBrowser = ConfigReader.get("browser");
        if (targetBrowser == null || targetBrowser.isBlank()) {
            targetBrowser = "chrome";
        }
        System.setProperty("browser", targetBrowser);
        log.info("Setting up driver for browser: " + targetBrowser + " for scenario: " + scenario.getName());

        WebDriver driver = DriverFactory.createDriver(targetBrowser);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        DriverManager.setDriver(driver);
    }

    @After
    public void tearDown(Scenario scenario) {
        log.info("Tearing down after scenario: " + scenario.getName());
        DriverManager.quitDriver();
    }
}
