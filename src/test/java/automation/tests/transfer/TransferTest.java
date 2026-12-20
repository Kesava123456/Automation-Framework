package automation.tests.transfer;

import automation.base.BankTestBase;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class TransferTest extends BankTestBase {
    @Test(groups = "bank", description = "BANK-05 Verify transfer selectors and empty amount")
    public void emptyTransfer() {
        var page = signIn().openSection("transfer");
        assertEquals(page.heading(), "Transfer Money");
        assertEquals(page.initialTransferAmount(), "");
    }
}
