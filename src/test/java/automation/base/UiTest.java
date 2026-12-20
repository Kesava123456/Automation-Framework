package automation.base;

import automation.config.Settings;
import automation.drivers.Browser;
import automation.reports.Report;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class UiTest {
    private static final ThreadLocal<WebDriver> SESSION = new ThreadLocal<>();

    protected final WebDriver driver() {
        return SESSION.get();
    }

    @BeforeMethod(alwaysRun = true)
    public final void openBrowser(java.lang.reflect.Method method) {
        org.slf4j.LoggerFactory.getLogger(getClass()).info("Starting {}", method.getAnnotation(org.testng.annotations.Test.class).description());
        SESSION.set(Browser.start());
        driver().manage().timeouts().pageLoadTimeout(Settings.timeout().multipliedBy(2));
    }

    @AfterMethod(alwaysRun = true)
    public final void closeBrowser(ITestResult result) {
        try {
            Report.record(result, driver());
        } finally {
            try {
                if (driver() != null) driver().quit();
            } finally {
                SESSION.remove();
            }
        }
    }
}
