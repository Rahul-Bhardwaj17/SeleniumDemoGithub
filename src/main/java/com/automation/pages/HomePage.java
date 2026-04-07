package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[text()=\"ProtoCommerce Home\"]")
    public WebElement checkoutButton;

    public HomePage(WebDriver driver) {
        super(driver);
    }
}
