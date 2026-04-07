package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.CheckoutPage;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    
    @Test(groups = "single")
    public void sampleCheckoutTest() {
        driver.get("https://example.com/cart");
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.proceedToCheckout();
    }
}
