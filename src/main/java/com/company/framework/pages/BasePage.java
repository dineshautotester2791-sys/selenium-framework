package com.company.framework.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.company.framework.driver.DriverManager;
import com.company.framework.enums.WaitStrategy;
import com.company.framework.utils.WaitUtils;

public class BasePage {

    protected final Logger log = LogManager.getLogger(this.getClass());

    protected void click(By locator, WaitStrategy strategy, String elementName) {
        WebElement element = WaitUtils.performExplicitWait(strategy, locator);
        element.click();
        log.info("Clicked on: {}", elementName); // Goes ONLY to Log4j2
    }

    protected void sendKeys(By locator, String text, WaitStrategy strategy, String elementName) {
        WebElement element = WaitUtils.performExplicitWait(strategy, locator);
        element.clear();
        element.sendKeys(text);
        log.info("Entered text '{}' into: {}", text, elementName); // Goes ONLY to Log4j2
    }

    protected String getText(By locator, WaitStrategy strategy) {
        String text = WaitUtils.performExplicitWait(strategy, locator).getText().trim();
        log.info("Fetched text '{}' from locator: {}", text, locator); // Goes ONLY to Log4j2
        return text;
    }

    public String getPageTitle() {
        return DriverManager.getDriver().getTitle();
    }
}