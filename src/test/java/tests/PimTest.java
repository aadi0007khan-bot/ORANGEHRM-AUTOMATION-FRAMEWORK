
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.PimPage;


public class PimTest extends BaseTest {

    @Test
    public void verifyPIMPage() {

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // Step 2: Create PIM Page object
        PimPage pimPage = new PimPage(driver);

        // Step 3: Click PIM menu
        pimPage.clickPIMMenu();

        // Step 4: Verify PIM page
        String actualTitle = pimPage.getPageTitle();

        Assert.assertEquals(
            actualTitle,
            "Employee Information",
            "PIM page verification failed"
        );

        System.out.println("PIM page opened successfully");
    }
}
