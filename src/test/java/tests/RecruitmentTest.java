
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.RecruitmentPage;

public class RecruitmentTest extends BaseTest {

    @Test
    public void verifyRecruitmentPage() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        RecruitmentPage recruitmentPage =
            new RecruitmentPage(driver);

        recruitmentPage.clickRecruitmentMenu();

        String actualTitle =
            recruitmentPage.getPageTitle();

        Assert.assertEquals(
            actualTitle,
            "Candidates",
            "Recruitment page verification failed"
        );

        System.out.println(
            "Recruitment page opened successfully"
        );
    }
}
