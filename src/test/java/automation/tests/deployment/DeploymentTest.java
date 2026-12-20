package automation.tests.deployment;

import automation.config.Settings;
import automation.base.UiTest;
import java.net.URI;
import org.testng.Reporter;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import static org.testng.Assert.assertFalse;

public class DeploymentTest extends UiTest {
    @Test(description = "DEP-01 Verify the configured landing page title", groups = "deployment")
    public void landingPageHasExpectedTitle() {
        String title = Settings.get("expected_title", "");
        assertFalse(title.isBlank(), "Set UI_EXPECTED_TITLE to the exact landing page title");
        String url = Settings.deploymentUrl();
        Reporter.getCurrentTestResult().setAttribute("targetHost", URI.create(url).getHost());
        driver().get(url);
        new WebDriverWait(driver(), Settings.timeout()).until(ExpectedConditions.titleIs(title));
    }
}
