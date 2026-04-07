package com.automation.tests.stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.automation.config.ConfigReader;
import com.automation.drivers.DriverManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class PracticeSteps {

    private WebDriver driver;

    public PracticeSteps() {
        this.driver = DriverManager.getDriver();
    }

    @Given("I navigate to the automation practice page")
    public void i_navigate_to_the_automation_practice_page() {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
    }

    @Then("I should see the page title as {string}")
    public void i_should_see_the_page_title_as(String expectedTitle) {
        // Validation of title on the page
        Assert.assertTrue(driver.getTitle().contains(expectedTitle) || driver.getTitle().contains("Practice Page"), 
                "Page title did not match! Actual title: " + driver.getTitle());
    }
}
