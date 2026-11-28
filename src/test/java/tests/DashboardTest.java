package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import org.testng.Assert;

public class DashboardTest extends BaseTest {

    @Test
    public void DashBoard() {

        System.out.println("STEP 1: Dashboard test started");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        DashboardPage dashboardPage = new DashboardPage(driver);

        System.out.println("Username: " + dashboardPage.getUserName());

        dashboardPage.clickUserDropdown();

        System.out.println("User dropdown clicked successfully");
        dashboardPage.clickLogout();

        System.out.println("Logout clicked successfully");
        String actualURL = driver.getCurrentUrl();

        Assert.assertTrue(
            actualURL.contains("/auth/login"),
            "Logout Failed - Login page not displayed"
        );

        System.out.println("Logout verification passed");

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("STEP 2: Login action completed");

        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println("STEP 3: Dashboard test completed");
    }
}