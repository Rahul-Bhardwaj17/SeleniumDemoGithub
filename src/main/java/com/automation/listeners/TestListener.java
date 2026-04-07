package com.automation.listeners;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Logger;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.automation.drivers.DriverManager;
import com.automation.utils.ScreenshotUtils;

public class TestListener implements ITestListener {
    private static final Logger log = Logger.getLogger(TestListener.class.getName());
    private static final DateTimeFormatter TS_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    @Override
    public void onTestStart(ITestResult result) {
        log.info("START: " + testId(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("PASS: " + testId(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.severe("FAIL: " + testId(result) + failureMessage(result));
        captureFailureScreenshot(result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warning("SKIP: " + testId(result) + failureMessage(result));
    }

    @Override
    public void onStart(ITestContext context) {
        log.info("Suite start: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info(
                "Suite finish: " + context.getName()
                        + " | passed=" + context.getPassedTests().size()
                        + " failed=" + context.getFailedTests().size()
                        + " skipped=" + context.getSkippedTests().size());
    }

    private void captureFailureScreenshot(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) {
            log.warning("No WebDriver found for screenshot: " + testId(result));
            return;
        }

        try {
            Path screenshotDir = Paths.get("test-output", "screenshots");
            Files.createDirectories(screenshotDir);

            String fileName = sanitize(result.getName()) + "_" + TS_FORMAT.format(LocalDateTime.now()) + ".png";
            Path screenshotPath = screenshotDir.resolve(fileName);

            ScreenshotUtils.takeScreenshot(driver, screenshotPath.toString());
            log.info("Screenshot saved: " + screenshotPath);
        } catch (Exception e) {
            log.warning("Unable to save screenshot for " + testId(result) + ": " + e.getMessage());
        }
    }

    private String testId(ITestResult result) {
        return result.getTestClass().getRealClass().getSimpleName() + "." + result.getMethod().getMethodName();
    }

    private String failureMessage(ITestResult result) {
        Throwable t = result.getThrowable();
        return t == null ? "" : " | reason=" + t.getClass().getSimpleName() + ": " + t.getMessage();
    }

    private String sanitize(String name) {
        return name == null ? "unknown_test" : name.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
}
