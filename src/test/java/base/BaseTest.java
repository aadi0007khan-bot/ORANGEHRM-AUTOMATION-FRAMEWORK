
package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;
//hi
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
    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();

        driver = null;

        System.out.println("Browser closed successfully");
    }
}
//HI jenkins activated
