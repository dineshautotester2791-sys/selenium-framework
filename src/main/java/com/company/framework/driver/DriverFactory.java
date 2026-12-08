package com.company.framework.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.company.framework.config.ConfigReader;
import com.company.framework.enums.BrowserType;

public final class DriverFactory {

    private DriverFactory() {}

    public static void initDriver() {
        if (DriverManager.getDriver() == null) {
            BrowserType browser = BrowserType.valueOf(ConfigReader.get("browser").toUpperCase());
            boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));

            WebDriver driver = switch (browser) {
                case CHROME -> {
                    ChromeOptions options = new ChromeOptions();
                    if (headless) {
                        options.addArguments("--headless=new");
                    }
                    yield new ChromeDriver(options);
                }
                case FIREFOX -> new FirefoxDriver();
                case EDGE -> new EdgeDriver();
            };

            driver.manage().window().maximize();
            DriverManager.setDriver(driver);
        }
    }

    public static void quitDriver() {
        if (DriverManager.getDriver() != null) {
            DriverManager.getDriver().quit();
            DriverManager.unload();
        }
    }
}