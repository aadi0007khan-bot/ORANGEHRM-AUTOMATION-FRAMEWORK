
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

public class RecruitmentPage extends BasePage {

    public RecruitmentPage(WebDriver driver) {
        super(driver);
    }

    private By recruitmentMenu =
        By.xpath("//span[normalize-space()='Recruitment']");

    private By pageTitle =
        By.xpath("//h5[normalize-space()='Candidates']");

    public void clickRecruitmentMenu() {
        click(recruitmentMenu);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }
}
