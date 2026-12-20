package automation.tests.demo;

import automation.base.UiTest;
import automation.pages.TaskPage;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class TaskTest extends UiTest {
    @Test(description = "DEMO-01 Save Review build", groups = {"smoke", "regression"})
    public void savesTask() {
        var page = new TaskPage(driver()).open();
        assertEquals(page.enterTask("Review build").save(), "Saved Review build");
    }

    @Test(description = "DEMO-02 Reject three spaces", groups = "regression")
    public void rejectsBlankTask() {
        var page = new TaskPage(driver()).open();
        String spaces = " ".repeat(3);
        page.enterTask(spaces);
        assertEquals(page.taskValue(), spaces, "Expected three spaces before saving");
        assertEquals(page.save(), "Enter a task");
    }
}
