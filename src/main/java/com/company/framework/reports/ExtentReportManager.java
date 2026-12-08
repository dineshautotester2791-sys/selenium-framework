package com.company.framework.reports;

import java.util.Objects;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.company.framework.driver.DriverManager;

public final class ExtentReportManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private ExtentReportManager() {}

    public static synchronized void initReports() {
        if (Objects.isNull(extent)) {
            extent = new ExtentReports();
            ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");
            spark.config().setReportName("Toolshop Automation Report");
            spark.config().setDocumentTitle("Execution Results");
            extent.attachReporter(spark);
        }
    }

    public static synchronized void flushReports() {
        if (Objects.nonNull(extent)) {
            extent.flush();
        }
    }

    public static void createTest(String testName) {
        initReports();
        TEST.set(extent.createTest(testName));
    }

    public static ExtentTest getTest() {
        if (TEST.get() == null) {
            createTest("Unnamed Test");
        }
        return TEST.get();
    }

    public static void unload() {
        TEST.remove();
    }

    // Attaches a screenshot on PASS or INFO step
    public static void attachPassScreenshot(String message) {
        if (DriverManager.getDriver() != null) {
            String base64 = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BASE64);
            getTest().pass(message,
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
        } else {
            getTest().pass(message);
        }
    }

    // Attaches a screenshot on FAILURE
    public static void attachScreenshotOnFailure(String message) {
        if (DriverManager.getDriver() != null) {
            String base64 = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BASE64);
            getTest().fail(message,
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
        } else {
            getTest().fail("Failed before browser started: " + message);
        }
    }
    
 // Logs a high-level text step in ExtentReport (no screenshot)
    public static void logStep(String message) {
        getTest().info(message);
    }

    // Logs a high-level step WITH a screenshot in ExtentReport
    public static void logStepWithScreenshot(String message) {
        if (DriverManager.getDriver() != null) {
            String base64 = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BASE64);
            getTest().info(message,
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
        } else {
            getTest().info(message);
        }
    }
}