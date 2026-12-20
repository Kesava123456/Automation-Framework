package automation.drivers;

import automation.config.Settings;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public final class Browser {
    private Browser() {}

    public static WebDriver start() {
        String headless = Settings.get("headless", "true");
        if (!headless.matches("true|false")) throw new IllegalArgumentException("Use true or false for headless");
        String[] args = Boolean.parseBoolean(headless)
                ? new String[]{"--headless=new", "--window-size=1440,1000"}
                : new String[]{"--window-size=1440,1000"};
        return switch (Settings.get("browser", "chrome")) {
            case "chrome" -> new ChromeDriver(new ChromeOptions().addArguments(args));
            case "edge" -> new EdgeDriver(new EdgeOptions().addArguments(args));
            default -> throw new IllegalArgumentException("Use chrome or edge for browser");
        };
    }
}
