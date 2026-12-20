package automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public final class BankLoginPage extends BasePage {
    public static final String URL = "https://qaplayground.com/bank/login";
    private static final By USER = By.id("login-username");
    private static final By PASSWORD = By.id("login-password");
    private static final By SIGN_IN = By.cssSelector("[data-testid='login-submit-btn']");
    private static final By DEMO_PASSWORD = By.xpath(
            "//tr[@data-testid='credential-row'][td[1]/span[normalize-space(.)='standard_user']]/td[2]/span");

    public BankLoginPage(WebDriver driver) {
        super(driver);
    }

    public BankDashboardPage signIn(String username, String password) {
        driver.get(URL);
        wait.until(visibilityOfElementLocated(USER));
        wait.until(urlToBe(URL));
        if (username == null && password == null) {
            username = "standard_user";
            password = text(DEMO_PASSWORD).trim();
        }
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            throw new IllegalArgumentException("Provide both BANK_USERNAME and BANK_PASSWORD or leave both unset");
        }
        type(USER, username);
        type(PASSWORD, password);
        click(SIGN_IN);
        return new BankDashboardPage(driver);
    }
}
