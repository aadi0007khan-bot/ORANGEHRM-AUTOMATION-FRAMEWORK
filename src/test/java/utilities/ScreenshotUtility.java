
package utilities;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {

    public static String captureScreenshot(
            WebDriver driver, String testName) {

        String timestamp = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
        );

        String folderPath = "ScreenShot";

        File folder = new File(folderPath);
        folder.mkdirs();

        String filePath = folderPath + "/"
                + testName + "_" + timestamp + ".png";

        try {
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File(filePath);

            FileHandler.copy(source, destination);

            return destination.getAbsolutePath();

        } catch (IOException e) {
            throw new RuntimeException(
                "Screenshot capture failed", e
            );
        }
    }
}
