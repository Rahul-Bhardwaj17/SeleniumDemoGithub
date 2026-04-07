package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.config.ConfigReader;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import com.automation.utils.WaitUtils;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    // checking testNG.XML => config => default browser = chrome
    @Test(dataProvider = "testData")
    public void sampleLoginTest(String username, String password) {
        driver.get(ConfigReader.get("baseUrl") + "loginpagePractise/");
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        // loginPage.login(ConfigReader.get("admin.username"),
        // ConfigReader.get("admin.password"));
        loginPage.login(username, password);
        System.out.println("Title: " + driver.getTitle());
        WaitUtils.waitForVisible(driver, homePage.checkoutButton, 10);
        Assert.assertEquals(driver.getCurrentUrl(), ConfigReader.get("baseUrl") +
                "angularpractice/shop");
    }

    @DataProvider
    public Object[][] testData() {
        Object[][] data = new Object[][] {
                { "user1", "pass1" },
                { "user2", "pass2" }
        };
        return data;
    }

}
