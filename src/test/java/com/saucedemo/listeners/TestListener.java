package com.saucedemo.listeners;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.saucedemo.tests.BaseTest;
import com.saucedemo.utils.ExtentReportManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("====== Test Suite Started: " + context.getName() + " ======");
        // Trigger report initialization
        ExtentReportManager.getReporter();
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("====== Test Suite Completed: " + context.getName() + " ======");
        ExtentReportManager.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("--- Test Started: " + result.getMethod().getMethodName() + " ---");
        ExtentReportManager.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("+++ Test Passed: " + result.getMethod().getMethodName() + " +++");
        ExtentReportManager.getTest().log(Status.PASS, "Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.err.println("!!! Test Failed: " + result.getMethod().getMethodName() + " !!!");
        ExtentReportManager.getTest().log(Status.FAIL, "Test Failed: " + result.getMethod().getMethodName());
        ExtentReportManager.getTest().log(Status.FAIL, result.getThrowable());

        // Capture screenshot if test instance is of type BaseTest (Selenium WebDriver tests)
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            try {
                String base64Screenshot = ((BaseTest) testClass).getScreenshotBase64();
                if (base64Screenshot != null && !base64Screenshot.isEmpty()) {
                    ExtentReportManager.getTest().fail("Failure Screenshot:",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
                }
            } catch (Exception e) {
                System.err.println("Failed to attach failure screenshot to report: " + e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("--- Test Skipped: " + result.getMethod().getMethodName() + " ---");
        ExtentReportManager.getTest().log(Status.SKIP, "Test Skipped: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            ExtentReportManager.getTest().log(Status.SKIP, result.getThrowable());
        }
    }
}
