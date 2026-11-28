
package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class AdminPage extends BasePage {

    private WebDriverWait wait;

    public AdminPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ================= ADMIN LOCATORS =================

    private By adminMenu =
            By.xpath("//span[text()='Admin']");

    private By pageTitle =
            By.xpath("//h6[text()='Admin']");

    // Add User button
    private By addButton =
            By.xpath("//button[normalize-space()='Add']");

    // User Role dropdown
    private By userRoleDropdown =
            By.xpath("//label[normalize-space()='User Role']"
                    + "/ancestor::div[contains(@class,'oxd-input-group')]"
                    + "//div[contains(@class,'oxd-select-text')]");

    // Employee Name
    private By employeeName =
            By.xpath("//label[normalize-space()='Employee Name']"
                    + "/ancestor::div[contains(@class,'oxd-input-group')]//input");

    // Status dropdown
    private By statusDropdown =
            By.xpath("//label[normalize-space()='Status']"
                    + "/ancestor::div[contains(@class,'oxd-input-group')]"
                    + "//div[contains(@class,'oxd-select-text')]");

    // Username
    private By usernameInput =
            By.xpath("//label[normalize-space()='Username']"
                    + "/ancestor::div[contains(@class,'oxd-input-group')]//input");

    // Password
    private By passwordInput =
            By.xpath("//label[normalize-space()='Password']"
                    + "/ancestor::div[contains(@class,'oxd-input-group')]//input");

    // Confirm Password
    private By confirmPasswordInput =
            By.xpath("//label[normalize-space()='Confirm Password']"
                    + "/ancestor::div[contains(@class,'oxd-input-group')]//input");

    // Save button
    private By saveButton =
            By.xpath("//button[normalize-space()='Save']");

    // Success message
    private By successMessage =
            By.xpath("//div[contains(@class,'oxd-toast-content')]");

    // Search buttons
    private By searchButton =
            By.xpath("//button[normalize-space()='Search']");

    private By resetButton =
            By.xpath("//button[normalize-space()='Reset']");

    // ================= DROPDOWN LOCATORS =================

    private By dropdownOption(String value) {
        return By.xpath(
                "//div[contains(@class,'oxd-select-option')]"
                + "[.//span[normalize-space()='" + value + "']]");
    }

    private By employeeSuggestion(String name) {
        return By.xpath(
                "//div[contains(@class,'oxd-autocomplete-option')]"
                + "[normalize-space(.)='" + name + "']");
    }

    // ================= ADMIN PAGE METHODS =================

    public void clickAdminMenu() {
        click(adminMenu);
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageTitle));
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    // ================= CREATE USER METHODS =================

    public void clickAdd() {
        click(addButton);
    }

    public void selectUserRole(String role) {

        click(userRoleDropdown);

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        dropdownOption(role))).click();
    }

    public void enterEmployeeName(String name) {
        sendKeys(employeeName, name);
    }

    public void selectEmployeeName(String name) {

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        employeeSuggestion(name)));

        option.click();
    }

    public void selectStatus(String status) {

        click(statusDropdown);

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        dropdownOption(status))).click();
    }

    public void enterNewUsername(String username) {
        sendKeys(usernameInput, username);
    }

    public void enterPassword(String pwd) {
        sendKeys(passwordInput, pwd);
    }

    public void enterConfirmPassword(String pwd) {
        sendKeys(confirmPasswordInput, pwd);
    }

    public void clickSave() {
        click(saveButton);
    }

    // Verify successful user creation
    public boolean isUserCreated() {

        try {
            String message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            successMessage)).getText();

            return message.contains("Successfully Saved");

        } catch (Exception e) {
            return false;
        }
    }

    // ================= SEARCH USER METHODS =================

    public void enterUsername(String username) {

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        usernameInput));

        input.clear();
        input.sendKeys(username);
    }

    public void clickSearch() {
        click(searchButton);
    }

    public void clickReset() {
        click(resetButton);
    }

    // Verify Admin user
    public boolean isAdminDisplayed() {

        By adminResult = By.xpath(
                "//div[contains(@class,'oxd-table-card')]"
                + "//div[@role='cell' and normalize-space()='Admin']");

        return !driver.findElements(adminResult).isEmpty();
    }

    // Verify newly created username
    public boolean isUserDisplayed(String username) {

        By userResult = By.xpath(
                "//div[contains(@class,'oxd-table-card')]"
                + "//div[@role='cell' and normalize-space()='"
                + username + "']");

        try {
            List<WebElement> results = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            userResult));

            return !results.isEmpty();

        } catch (Exception e) {
            return false;
        }
    }

    // Verify employee search result
    public boolean isEmployeeDisplayed(String name) {

        By employeeResult = By.xpath(
                "//div[contains(@class,'oxd-table-card')]"
                + "//div[@role='cell' and normalize-space()='"
                + name + "']");

        try {
            return !wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            employeeResult)).isEmpty();

        } catch (Exception e) {
            return false;
        }
    }
}
