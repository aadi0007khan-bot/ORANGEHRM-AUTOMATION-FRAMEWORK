package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

public class DashboardPage extends BasePage {
	private By userDropdown =
	        By.cssSelector(".oxd-userdropdown-name");
    

    public DashboardPage(WebDriver driver) {
        super(driver);
    }
    public void clickUserDropdown() {
        click(userDropdown);
    }

    public String getUserName() {
        return getText(userDropdown);
    }
    private By logoutButton =
            By.xpath("//a[text()='Logout']");

    public void clickLogout() {
        click(logoutButton);
    }
}