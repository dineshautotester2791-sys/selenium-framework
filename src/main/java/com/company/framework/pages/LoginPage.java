package com.company.framework.pages;

import org.openqa.selenium.By;
import com.company.framework.enums.WaitStrategy;
import com.company.framework.reports.ExtentReportManager;

public final class LoginPage extends BasePage {

    private final By emailInput = By.cssSelector("[data-test='email']");
    private final By passwordInput = By.cssSelector("[data-test='password']");
    private final By loginButton = By.cssSelector("[data-test='login-submit']");
    private final By errorMessage = By.cssSelector("[data-test='login-error']");
    private final By pageHeading = By.cssSelector("[data-test='page-title']");

    public LoginPage enterEmail(String email) {
        sendKeys(emailInput, email, WaitStrategy.VISIBLE, "Email Field");
        return this; // Logged in Log4j2 only
    }

    public LoginPage enterPassword(String password) {
        sendKeys(passwordInput, password, WaitStrategy.VISIBLE, "Password Field");
        return this; // Logged in Log4j2 only
    }

    public LoginPage clickLogin() {
        ExtentReportManager.logStepWithScreenshot("Entered credentials and submitting login form");
        click(loginButton, WaitStrategy.CLICKABLE, "Login Submit Button");
        return this;
    }

    public String getErrorMessage() {
        return getText(errorMessage, WaitStrategy.VISIBLE);
    }

    public String getAccountHeading() {
        return getText(pageHeading, WaitStrategy.VISIBLE);
    }
}