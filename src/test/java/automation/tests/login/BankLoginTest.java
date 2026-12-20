package automation.tests.login;

import automation.base.BankTestBase;
import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

public class BankLoginTest extends BankTestBase {
    @Test(groups = "bank", description = "BANK-01 Sign in to SecureBank and sign out")
    public void standardUserCanSignInAndOut() {
        var dashboard = signIn();
        String greeting = dashboard.welcomeMessage();
        assertTrue(greeting.startsWith("Welcome back, ") && !greeting.substring("Welcome back, ".length()).isBlank(),
                "Expected a personalized welcome heading");
        dashboard.logout();
    }
}
