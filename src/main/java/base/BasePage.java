
package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Reusable click method
    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    // Reusable sendKeys method
    public void sendKeys(By locator, String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
            .sendKeys(value);
    }

    // Reusable getText method
    public String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
                    .getText();
    }
}
