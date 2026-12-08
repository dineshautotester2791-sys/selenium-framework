package com.company.tests.listeners;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.company.framework.reports.ExtentReportManager;

public class TestListener implements ITestListener, ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        ExtentReportManager.initReports();
    }

    @Override
    public void onFinish(ISuite suite) {
        ExtentReportManager.flushReports();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentReportManager.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.attachPassScreenshot("Test passed successfully.");
        ExtentReportManager.unload();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentReportManager.attachScreenshotOnFailure(result.getThrowable().getMessage());
        ExtentReportManager.unload();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.getTest().skip("Test skipped.");
        ExtentReportManager.unload();
    }
}