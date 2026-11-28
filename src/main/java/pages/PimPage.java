
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

public class PimPage extends BasePage {

    public PimPage(WebDriver driver) {
        super(driver);
    }

    private By pimMenu =
        By.xpath("//span[normalize-space()='PIM']");

    private By pageTitle =
        By.xpath("//h5[normalize-space()='Employee Information']");

    public void clickPIMMenu() {
        click(pimMenu);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }
}
