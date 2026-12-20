package automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public final class BankSectionPage extends BasePage {
    private final String section;

    BankSectionPage(WebDriver driver, String section) {
        super(driver);
        this.section = section;
        click(id("sidebar-link-" + section));
        wait.until(urlToBe("https://qaplayground.com/bank/" + section));
    }

    private By id(String key) {
        return By.cssSelector("[data-testid='" + key + "']");
    }

    public String heading() {
        return text(id(section + "-page-title"));
    }

    public String accountName() { return text(id("account-row-name")); }
    public String balance() { return text(id("account-row-balance")); }
    public String transaction() { return text(id("all-txn-description")); }
    public String amount() { return text(id("all-txn-amount")); }
    public String profileName() { return text(id("profile-first-name")); }

    public boolean canEditProfile() {
        return wait.until(elementToBeClickable(id("edit-profile-btn"))).isEnabled();
    }

    public String initialTransferAmount() {
        wait.until(visibilityOfElementLocated(id("transfer-from-select")));
        wait.until(visibilityOfElementLocated(id("transfer-to-select")));
        return wait.until(visibilityOfElementLocated(id("transfer-amount-input"))).getDomProperty("value");
    }
}
