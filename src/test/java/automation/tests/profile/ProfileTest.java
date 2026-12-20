package automation.tests.profile;

import automation.base.BankTestBase;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class ProfileTest extends BankTestBase {
    @Test(groups = "bank", description = "BANK-04 Verify personal details and edit control")
    public void profileDetails() {
        var page = signIn().openSection("profile");
        assertEquals(page.heading(), "Profile & Settings");
        assertFalse(page.profileName().isBlank());
        assertTrue(page.canEditProfile());
    }
}
