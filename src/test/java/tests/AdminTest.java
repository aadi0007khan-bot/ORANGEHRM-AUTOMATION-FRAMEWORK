
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.AdminPage;

public class AdminTest extends BaseTest {

    @Test
    public void verifyCreateAndSearchAdminUser() {

        // 1. Login to OrangeHRM
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("Admin", "admin123");

        System.out.println("Login successful");

        // 2. Open Admin Module
        AdminPage adminPage = new AdminPage(driver);

        adminPage.clickAdminMenu();

        Assert.assertEquals(
            adminPage.getPageTitle(),
            "Admin",
            "Admin page verification failed"
        );

        System.out.println("Admin page opened successfully");

        // 3. Generate unique username
        String username = "TestUser"
                + System.currentTimeMillis();

        String employee = "Siva Test";
        String password = "Test@12345";

        // 4. Click Add User
        adminPage.clickAdd();

        System.out.println("Add user form opened");

        // 5. Select User Role
        adminPage.selectUserRole("ESS");

        // 6. Select Employee
        adminPage.enterEmployeeName(employee);

        adminPage.selectEmployeeName(employee);

        // 7. Select Status
        adminPage.selectStatus("Enabled");

        // 8. Enter Username
        adminPage.enterNewUsername(username);

        // 9. Enter Password
        adminPage.enterPassword(password);

        adminPage.enterConfirmPassword(password);

        // 10. Save User
        adminPage.clickSave();

        System.out.println("User save button clicked");

        // 11. Verify User Creation
        Assert.assertTrue(
            adminPage.isUserCreated(),
            "New user creation failed"
        );

        System.out.println("New user created successfully");

        // 12. Search Newly Created User
        adminPage.enterUsername(username);

        adminPage.clickSearch();

        // 13. Verify Search Result
        Assert.assertTrue(
            adminPage.isUserDisplayed(username),
            "Newly created user not found"
        );

        System.out.println("New user search successful");

    }
}
