
package utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	private final WebDriverWait wait;
    public WebDriverUtility(WebDriver driver) {
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    public void waitForElementVisible(WebElement element) {
        wait.until(
                ExpectedConditions.visibilityOf(element));
    }

    public void waitForElementClickable(WebElement element) {
        wait.until(
                ExpectedConditions.elementToBeClickable(element));
    }

    public void click(WebElement element) {
        waitForElementClickable(element);
        element.click();
    }

    public void sendKeys(WebElement element, String value) {
        waitForElementVisible(element);
        element.clear();
        element.sendKeys(value);
    }

    public String getText(WebElement element) {
        waitForElementVisible(element);
        return element.getText();
    }

    public void selectDropdownOption(WebElement element) {
        waitForElementClickable(element);
        element.click();
    }
}
