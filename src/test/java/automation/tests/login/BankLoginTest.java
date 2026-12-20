package automation.tests.login;

import automation.base.UiTest;
import automation.pages.BankLoginPage;
import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

public class BankLoginTest extends UiTest {
    @Test(groups = "bank", description = "BANK-01 Sign in to SecureBank and sign out")
    public void standardUserCanSignInAndOut() {
        var dashboard = new BankLoginPage(driver()).signIn(
                System.getenv("BANK_USERNAME"), System.getenv("BANK_PASSWORD"));
        String greeting = dashboard.welcomeMessage();
        assertTrue(greeting.startsWith("Welcome back, ") && !greeting.substring("Welcome back, ".length()).isBlank(),
                "Expected a personalized welcome heading");
        dashboard.logout();
    }
}
