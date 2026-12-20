package automation.tests.accounts;

import automation.base.BankTestBase;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class AccountsTest extends BankTestBase {
    @Test(groups = "bank", description = "BANK-02 Verify account name and balance")
    public void accountSummary() {
        var page = signIn().openSection("accounts");
        assertEquals(page.heading(), "My Accounts");
        assertFalse(page.accountName().isBlank());
        assertTrue(page.balance().matches(".*[0-9].*"));
    }
}
