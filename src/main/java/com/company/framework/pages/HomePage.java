package com.company.framework.pages;

import org.openqa.selenium.By;
import com.company.framework.enums.WaitStrategy;
import com.company.framework.reports.ExtentReportManager;

public final class HomePage extends BasePage {

    private final By signInNavLink = By.cssSelector("[data-test='nav-sign-in']");

    public LoginPage clickSignIn() {
        click(signInNavLink, WaitStrategy.CLICKABLE, "Sign In Navigation Link");
        ExtentReportManager.logStep("Navigated to Sign In page"); // Logged in ExtentReport (text only)
        return new LoginPage();
    }
}