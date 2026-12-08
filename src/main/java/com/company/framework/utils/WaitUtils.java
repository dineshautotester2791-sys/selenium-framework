package com.company.framework.utils;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.company.framework.config.ConfigReader;
import com.company.framework.driver.DriverManager;
import com.company.framework.enums.WaitStrategy;

public final class WaitUtils {

    private WaitUtils() {}

    public static WebElement performExplicitWait(WaitStrategy strategy, By locator) {
        long timeout = Long.parseLong(ConfigReader.get("timeout"));
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(timeout));

        return switch (strategy) {
            case CLICKABLE -> wait.until(ExpectedConditions.elementToBeClickable(locator));
            case PRESENCE -> wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            case VISIBLE -> wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            case NONE -> DriverManager.getDriver().findElement(locator);
        };
    }
}