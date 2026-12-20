package automation.base;

import automation.config.Settings;
import automation.drivers.Browser;
import automation.reports.Report;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class UiTest {
    private static final Logger LOG = LoggerFactory.getLogger(UiTest.class);
    private static final ThreadLocal<WebDriver> SESSION = new ThreadLocal<>();

    protected final WebDriver driver() {
        return SESSION.get();
    }

    @BeforeMethod(alwaysRun = true)
    public final void openBrowser(java.lang.reflect.Method method) {
        var annotation = method.getAnnotation(org.testng.annotations.Test.class);
        String name = annotation == null || annotation.description().isBlank() ? method.getName() : annotation.description();
        MDC.put("caseId", name.split(" ", 2)[0]);
        MDC.put("browser", Settings.get("browser", "chrome"));
        LOG.info("Starting {}", name);
        SESSION.set(Browser.start());
        driver().manage().timeouts().pageLoadTimeout(Settings.timeout().multipliedBy(2));
    }

    @AfterMethod(alwaysRun = true)
    public final void closeBrowser(ITestResult result) {
        try {
            MDC.put("durationMs", String.valueOf(result.getEndMillis() - result.getStartMillis()));
            String status = result.isSuccess() ? "PASS" : result.getStatus() == ITestResult.SKIP ? "SKIP" : "FAIL";
            MDC.put("status", status);
            if (result.getThrowable() != null) MDC.put("errorType", result.getThrowable().getClass().getSimpleName());
            LOG.info("Finished {} {}", result.getMethod().getMethodName(), status);
            Report.record(result, driver());
        } finally {
            try {
                if (driver() != null) driver().quit();
            } finally {
                SESSION.remove();
                MDC.clear();
            }
        }
    }
}
