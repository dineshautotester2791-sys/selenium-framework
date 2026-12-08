package com.company.tests.web;

import static org.assertj.core.api.Assertions.assertThat;
import java.util.Map;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.company.framework.pages.HomePage;
import com.company.framework.pages.LoginPage;
import com.company.framework.utils.ExcelUtils;
import com.company.tests.base.BaseTest;

public final class LoginTest extends BaseTest {

    @DataProvider(name = "loginSheetData")
    public Object[][] getLoginData() {
        return ExcelUtils.getTestData("LoginData");
    }

    @Test(dataProvider = "loginSheetData")
    public void verifyToolshopLogin(Map<String, String> data) {
        LoginPage loginPage = new HomePage()
                .clickSignIn()
                .enterEmail(data.get("email"))
                .enterPassword(data.get("password"))
                .clickLogin();
        
        if ("valid".equalsIgnoreCase(data.get("expectedResult"))) {
           // assertThat(loginPage.getAccountHeading()).isEqualTo("My account");
        } else {
          //  assertThat(loginPage.getErrorMessage()).contains("Invalid email or password");
        }
    }
}