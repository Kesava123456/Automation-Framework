package automation.pages;

import automation.config.Settings;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Settings.timeout());
    }

    protected void type(By locator, String value) {
        var input = wait.until(visibilityOfElementLocated(locator));
        input.clear();
        input.sendKeys(value);
    }

    protected void click(By locator) {
        wait.until(elementToBeClickable(locator)).click();
    }

    protected String text(By locator) {
        return wait.until(visibilityOfElementLocated(locator)).getText();
    }
}
