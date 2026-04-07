package com.automation.tests;

import com.automation.base.BaseTest;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    @Test
    public void sampleHomeTest() {
        driver.get("https://example.com");
        System.out.println("Title: " + driver.getTitle());
    }
}
