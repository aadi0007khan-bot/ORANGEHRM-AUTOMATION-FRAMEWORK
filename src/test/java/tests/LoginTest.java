package tests;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void orangeHRMLogin() throws IOException {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("Admin", "admin123");

        WebDriverWait wait = new WebDriverWait(
            driver, java.time.Duration.ofSeconds(10)
        );

        boolean dashboard = wait.until(
            ExpectedConditions.urlContains("dashboard")
        );

        Assert.assertTrue(dashboard, "Login Failed");

        System.out.println("POM Login Successful");

        File src = ((TakesScreenshot) driver)
            .getScreenshotAs(OutputType.FILE);

        File folder = new File("ScreenShot");
        folder.mkdirs();

        String dateTime = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

        org.openqa.selenium.io.FileHandler.copy(
            src, new File(folder, "OrangeHRM_" + dateTime + ".png")
        );
    }
}