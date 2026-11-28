
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

public class LeavePage extends BasePage {

    public LeavePage(WebDriver driver) {
        super(driver);
    }

    private By leaveMenu =
        By.xpath("//span[normalize-space()='Leave']");

    private By pageTitle =
        By.xpath("//h5[normalize-space()='Leave List']");

    public void clickLeaveMenu() {
        click(leaveMenu);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }
}
