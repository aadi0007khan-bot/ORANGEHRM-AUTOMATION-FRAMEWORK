package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    // Launch browser before every test
    @BeforeMethod
    public void setUp() {

        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();

        driver.get(
            "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        );

        System.out.println("Browser launched successfully");
    }

    // Close browser after every test
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        try {
            DriverFactory.quitDriver();
        } finally {
            driver = null;
            System.out.println("Browser cleanup completed");
        }
    }

    // Jenkins activated
}