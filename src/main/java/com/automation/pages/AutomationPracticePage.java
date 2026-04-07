package com.automation.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class AutomationPracticePage extends BasePage {

    @FindBy(xpath = "//input[@value=\"radio1\"]")
    public WebElement radio1;

    @FindBy(xpath = "//input[@id=\"checkBoxOption1\"]")
    public WebElement checkBox1;

    @FindBy(xpath = "//input[@id=\"checkBoxOption2\"]")
    public WebElement checkBox2;

    @FindBy(xpath = "//input[@id=\"checkBoxOption3\"]")
    public WebElement checkBox3;

    @FindBy(xpath = "//select[@id=\"dropdown-class-example\"]")
    public WebElement dropDown;

    @FindBy(xpath = "//a[text()=\"Broken Link\"]")
    public WebElement brokenLink;

    @FindBy(xpath = "//div[@id=\"gf-BIG\"]//ul//li/a")
    public List<WebElement> footerLinks;

    @FindBy(css = "#alertbtn")
    public WebElement alertBtn;

    @FindBy(css = "#confirmbtn")
    public WebElement confirmBtn;

    @FindBy(css = "#courses-iframe")
    public WebElement iframe;

    @FindBy(xpath = "(//a[text()=\"Home\"])[1]")
    public WebElement homeLink;

    @FindBy(css = "fieldset a#opentab")
    public WebElement openNewTab;

    @FindBy(css = "h1._title_sop4k_21")
    public WebElement titleText;

    @FindBy(id = "name")
    public WebElement nameInput;

    public AutomationPracticePage(WebDriver driver) {
        super(driver);
    }

    public void selectRadioBtn() {
        radio1.click();
    }

    public void selectCheckBox() {
        checkBox1.click();
        checkBox2.click();
    }

    public void selectDropDown() {
        new Select(dropDown).selectByVisibleText("Option3");
    }

    public boolean isRadioBtnSelected() {
        return radio1.isSelected();
    }

    public boolean isCheckBoxSelected() {
        return (checkBox1.isSelected() && checkBox2.isSelected());
    }

    public boolean isDropDownSelected() {
        return new Select(dropDown).getFirstSelectedOption().getText().equals("Option3");
    }

    public void clickOnFooterLink() {
        brokenLink.click();
    }

    public void clickOnFooterLinks(int index) {
        footerLinks.get(index).click();
    }

    public void acceptAlert() {
        alertBtn.click();
    }

    public void clickOnConfirmBtn() {
        confirmBtn.click();
    }

    public void switchToIframe() {
        driver.switchTo().frame(iframe);
    }

    public void clickOnHomeLink() {
        homeLink.click();
    }

    public void clickOnOpenNewTab() {
        openNewTab.click();
    }

    public String getTitleText() {
        return titleText.getText();
    }

    public void enterName(String name) {
        nameInput.sendKeys(name);
    }
}
