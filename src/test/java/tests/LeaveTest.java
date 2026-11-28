
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.LeavePage;

public class LeaveTest extends BaseTest {

    @Test
    public void verifyLeavePage() {

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // Step 2: Create Leave Page object
        LeavePage leavePage = new LeavePage(driver);

        // Step 3: Click Leave menu
        leavePage.clickLeaveMenu();

        // Step 4: Verify Leave page title
        String actualTitle = leavePage.getPageTitle();

        Assert.assertEquals(
            actualTitle,
            "Leave List",
            "Leave page verification failed"
        );

        System.out.println("Leave page opened successfully");
    }
}
