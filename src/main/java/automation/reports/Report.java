package automation.reports;

import automation.config.Settings;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.*;
import org.testng.*;

public final class Report {
    private Report() {}
    private static final ExtentReports REPORT = new ExtentReports();

    public static void start() {
        REPORT.attachReporter(new ExtentSparkReporter("target/extent/index.html"));
        REPORT.setSystemInfo("Browser", Settings.get("browser", "chrome"));
    }

    public static void configurationFailure(ITestResult result) {
        REPORT.createTest(result.getMethod().getQualifiedName()).fail(result.getThrowable());
    }

    public static void record(ITestResult result, WebDriver driver) {
        var method = result.getMethod();
        String description = method.getDescription();
        ExtentTest test = REPORT.createTest(description == null || description.isBlank()
                ? method.getQualifiedName() : description, method.getQualifiedName())
                .assignCategory(method.getGroups());
        if (driver instanceof HasCapabilities browser) {
            var capabilities = browser.getCapabilities();
            test.info("Browser: " + capabilities.getBrowserName() + " " + capabilities.getBrowserVersion());
        }
        if (result.getAttribute("targetHost") instanceof String host) {
            test.info("Configured host: " + host);
        }
        if (result.isSuccess()) {
            test.pass("Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Skipped");
        } else {
            test.fail(result.getThrowable());
            if (driver instanceof TakesScreenshot camera) {
                try {
                    test.addScreenCaptureFromBase64String(camera.getScreenshotAs(OutputType.BASE64));
                } catch (RuntimeException e) {
                    test.warning("Screenshot unavailable: " + e.getClass().getSimpleName());
                }
            }
        }
    }

    public static void finish() {
        REPORT.flush();
    }
}
