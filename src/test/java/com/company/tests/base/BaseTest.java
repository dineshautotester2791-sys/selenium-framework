package com.company.tests.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.company.framework.config.ConfigReader;
import com.company.framework.driver.DriverFactory;
import com.company.framework.driver.DriverManager;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver();
        DriverManager.getDriver().get(ConfigReader.get("url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
    
    
}