package com.automation.tests.stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.automation.config.ConfigReader;
import com.automation.drivers.DriverManager;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import com.automation.utils.WaitUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;

    private void initializePages() {
        driver = DriverManager.getDriver();
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized. Check Cucumber hooks setup.");
        }
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
    }

    @Given("I navigate to the login page")
    public void i_navigate_to_the_login_page() {
        initializePages();
        driver.get(ConfigReader.get("baseUrl") + "loginpagePractise/");
    }

    // @When("I log in with valid credentials")
    // public void i_log_in_with_valid_credentials() {
    //     initializePages();
    //     loginPage.login(ConfigReader.get("admin.username"), ConfigReader.get("admin.password"));
    // }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        initializePages();
        loginPage.login(username, password);
    }

    @Then("I should see login result {string}")
    public void i_should_see_login_result(String result) {
        initializePages();
        if ("success".equalsIgnoreCase(result)) {
            WaitUtils.waitForVisible(driver, homePage.checkoutButton, 10);
            Assert.assertEquals(driver.getCurrentUrl(), ConfigReader.get("baseUrl") + "angularpractice/shop");
        } else {
            Assert.assertTrue(loginPage.isLoginErrorDisplayed(), "Expected login error message for invalid credentials.");
        }
    }
}
