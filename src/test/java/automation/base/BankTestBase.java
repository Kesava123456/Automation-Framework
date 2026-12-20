package automation.base;

import automation.pages.BankDashboardPage;
import automation.pages.BankLoginPage;

public abstract class BankTestBase extends UiTest {
    protected BankDashboardPage signIn() {
        return new BankLoginPage(driver()).signIn(System.getenv("BANK_USERNAME"), System.getenv("BANK_PASSWORD"));
    }
}
