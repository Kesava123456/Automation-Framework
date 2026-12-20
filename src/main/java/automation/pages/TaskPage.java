package automation.pages;

import java.util.Objects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class TaskPage extends BasePage {
    private final By task = By.id("task");
    private final By save = By.id("save");
    private final By status = By.id("status");

    public TaskPage(WebDriver driver) {
        super(driver);
    }

    public TaskPage open() {
        driver.get(Objects.requireNonNull(getClass().getResource("/testdata/tasks.html")).toExternalForm());
        return this;
    }

    public TaskPage enterTask(String name) {
        type(task, name);
        if (!name.equals(taskValue())) {
            System.out.println("Task input differed before submission. Clearing and re-entering once.");
            type(task, name);
            if (!name.equals(taskValue())) {
                throw new AssertionError("Task field did not retain the requested input after re-entry");
            }
        }
        return this;
    }

    public String taskValue() {
        return driver.findElement(task).getDomProperty("value");
    }

    public String save() {
        click(save);
        return text(status);
    }

    public String submit(String name) {
        return enterTask(name).save();
    }
}
