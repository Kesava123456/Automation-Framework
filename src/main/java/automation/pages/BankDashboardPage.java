package automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public final class BankDashboardPage extends BasePage {
    private static final By WELCOME = By.cssSelector("[data-testid='dashboard-welcome-message']");
    private static final By LOGOUT = By.cssSelector("[data-testid='topbar-logout-btn']");

    BankDashboardPage(WebDriver driver) {
        super(driver);
        wait.until(urlToBe("https://qaplayground.com/bank/dashboard"));
        wait.until(elementToBeClickable(LOGOUT));
    }

    public BankSectionPage openSection(String section) {
        return new BankSectionPage(driver, section);
    }

    public String welcomeMessage() {
        return text(WELCOME);
    }

    public void logout() {
        click(LOGOUT);
        wait.until(urlToBe(BankLoginPage.URL));
        wait.until(visibilityOfElementLocated(By.id("login-username")));
    }
}
