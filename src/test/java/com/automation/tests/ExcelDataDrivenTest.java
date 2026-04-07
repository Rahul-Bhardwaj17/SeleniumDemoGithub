package com.automation.tests;

import com.automation.data.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExcelDataDrivenTest {

    @Test(dataProvider = "excelData", dataProviderClass = TestDataProvider.class)
    public void readLoginDataFromExcel(String username, String password, String role) {
        System.out.println("Username: " + username + ", Password: " + password + ", Role: " + role);
        Assert.assertFalse(username.isBlank(), "Username should not be blank");
        Assert.assertFalse(password.isBlank(), "Password should not be blank");
        Assert.assertFalse(role.isBlank(), "Role should not be blank");
    }
}
