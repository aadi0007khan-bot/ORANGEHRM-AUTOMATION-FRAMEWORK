
package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    // ThreadLocal WebDriver for thread-safe execution
    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    // Initialize browser
    public static void initDriver() {

        if (driver.get() != null) {
            return;
        }

        ChromeOptions options = new ChromeOptions();

        // Chrome browser configuration
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");

        WebDriver webDriver = new ChromeDriver(options);

        driver.set(webDriver);

        // Browser timeout configuration
        webDriver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(30));

        webDriver.manage().timeouts()
                .scriptTimeout(Duration.ofSeconds(15));
    }

    // Get current WebDriver instance
    public static WebDriver getDriver() {

        if (driver.get() == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialized. Call initDriver() first."
            );
        }

        return driver.get();
    }

    // Close browser
    public static void quitDriver() {

        WebDriver webDriver = driver.get();

        if (webDriver != null) {
            try {
                webDriver.quit();
            } finally {
                driver.remove();
            }
        }
    }
}
