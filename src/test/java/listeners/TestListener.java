
package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import base.DriverFactory;
import utilities.ExtentReportManager;
import utilities.ScreenshotUtility;

public class TestListener implements ITestListener {

    private static final ExtentReports extent =
            ExtentReportManager.getInstance();

    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                extent.createTest(result.getMethod().getMethodName());

        test.set(extentTest);
        extentTest.info("Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTest extentTest = test.get();

        if (extentTest != null) {
            extentTest.pass("Test passed successfully");
        }

        test.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest extentTest = test.get();

        if (extentTest == null) {
            return;
        }

        extentTest.fail(result.getThrowable());

        try {
            WebDriver driver = DriverFactory.getDriver();

            String screenshotPath =
                    ScreenshotUtility.captureScreenshot(
                            driver,
                            result.getMethod().getMethodName());

            extentTest.fail(
                    "Failure Screenshot",
                    MediaEntityBuilder
                            .createScreenCaptureFromPath(screenshotPath)
                            .build());

        } catch (Exception e) {
            extentTest.warning(
                    "Screenshot could not be captured: "
                            + e.getMessage());
        }

        test.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest extentTest = test.get();

        if (extentTest != null) {

            if (result.getThrowable() != null) {
                extentTest.skip(result.getThrowable());
            } else {
                extentTest.skip("Test skipped");
            }
        }

        test.remove();
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
