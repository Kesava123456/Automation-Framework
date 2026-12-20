package automation.tests.transactions;

import automation.base.BankTestBase;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class TransactionsTest extends BankTestBase {
    @Test(groups = "bank", description = "BANK-03 Verify transaction description and amount")
    public void transactionHistory() {
        var page = signIn().openSection("transactions");
        assertEquals(page.heading(), "Transactions");
        assertFalse(page.transaction().isBlank());
        assertTrue(page.amount().matches(".*[0-9].*"));
    }
}
