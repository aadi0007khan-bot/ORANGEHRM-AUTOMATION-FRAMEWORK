
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class LoginPage extends BasePage {

    // Locators
    private By username = By.name("username");
    private By password = By.name("password");
    private By loginButton = By.xpath("//button[@type='submit']");

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Enter Username
    public void enterUsername(String user) {
        sendKeys(username, user);
    }

    // Enter Password
    public void enterPassword(String pass) {
        sendKeys(password, pass);
    }

    // Click Login Button
    public void clickLogin() {
        click(loginButton);
    }

    // Complete Login Action
    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }
}
