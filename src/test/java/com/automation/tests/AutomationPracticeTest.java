package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.config.ConfigReader;
import com.automation.pages.AutomationPracticePage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class AutomationPracticeTest extends BaseTest {
    // checking testNG.XML => config => default browser = chrome
    @Test
    public void radioBtnTest() {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
        AutomationPracticePage automationPracticePage = new AutomationPracticePage(driver);
        automationPracticePage.selectRadioBtn();
        Assert.assertTrue(automationPracticePage.isRadioBtnSelected());
    }

    @Test
    public void dropDownTest() {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
        AutomationPracticePage automationPracticePage = new AutomationPracticePage(driver);
        automationPracticePage.selectDropDown();
        Assert.assertTrue(automationPracticePage.isDropDownSelected());
    }

    @Test
    public void checkBoxTest() {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
        AutomationPracticePage automationPracticePage = new AutomationPracticePage(driver);
        automationPracticePage.selectCheckBox();
        Assert.assertTrue(automationPracticePage.isCheckBoxSelected());
    }

    @Test
    public void clickOnFooterLink() throws InterruptedException {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
        AutomationPracticePage automationPracticePage = new AutomationPracticePage(driver);
        automationPracticePage.clickOnFooterLink();
        // Thread.sleep(5000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));//
        wait.until(ExpectedConditions.urlContains("broken"));
        Assert.assertTrue(driver.getCurrentUrl().contains("broken"));
    }

    @Test
    public void clickOnFooterLinks() throws InterruptedException {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
        AutomationPracticePage automationPracticePage = new AutomationPracticePage(driver);
        for (int i = 0; i < automationPracticePage.footerLinks.size(); i++) {
            automationPracticePage.clickOnFooterLinks(i);
            Thread.sleep(3000);
            Assert.assertNotEquals(driver.getCurrentUrl(), ConfigReader.get("baseUrl") + "AutomationPractice/");
            driver.navigate().back();
        }

    }

    @Test
    public void acceptAlert() throws InterruptedException {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
        AutomationPracticePage automationPracticePage = new AutomationPracticePage(driver);
        automationPracticePage.acceptAlert();
        Thread.sleep(2000);
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    @Test
    public void confirmAcceptAlert() throws InterruptedException {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
        AutomationPracticePage automationPracticePage = new AutomationPracticePage(driver);
        automationPracticePage.enterName("Rahul");
        automationPracticePage.clickOnConfirmBtn();
        Thread.sleep(2000);
        Alert alert = driver.switchTo().alert();
        Assert.assertTrue(alert.getText().contains("Rahul"));
        alert.accept();
    }

    @Test
    public void dismissAlert() throws InterruptedException {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
        AutomationPracticePage automationPracticePage = new AutomationPracticePage(driver);
        automationPracticePage.clickOnConfirmBtn();
        Thread.sleep(5000); // hey pause the script for 2 second here
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }

    @Test
    public void switchToIframe() throws InterruptedException {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
        AutomationPracticePage automationPracticePage = new AutomationPracticePage(driver);
        automationPracticePage.switchToIframe();
        Thread.sleep(2000);
        automationPracticePage.clickOnHomeLink();
        Thread.sleep(2000);
        driver.switchTo().defaultContent();
    }

    @Test
    public void switchToWindow() {
        driver.get(ConfigReader.get("baseUrl") + "AutomationPractice/");
        AutomationPracticePage automationPracticePage = new AutomationPracticePage(driver);
        String parentID = driver.getWindowHandle();

        automationPracticePage.clickOnOpenNewTab();

        // Wait for the new window to open (max 10 seconds)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        // Get all handles and switch to the new one
        Set<String> allHandles = driver.getWindowHandles();
        for (String handle : allHandles) {
            if (!(handle.equals(parentID))) {
                driver.switchTo().window(handle);
                break;
            }
        }

        // Validate the title on the new page
        String titleText = automationPracticePage.getTitleText();
        Assert.assertEquals(titleText.trim(), "Foundations of Modern Higher Education");

        // Cleanup: Close the new window and switch back to parent
        driver.close();
        driver.switchTo().window(parentID);
    }
}
