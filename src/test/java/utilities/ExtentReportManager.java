package utilities;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.io.File;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            String reportPath =
                    System.getProperty("user.dir")
                    + "/ExtentReports/OrangeHRMReport.html";

            File folder = new File("ExtentReports");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle(
                    "OrangeHRM Automation Report");

            sparkReporter.config().setReportName(
                    "OrangeHRM Test Execution Report");

            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project", "OrangeHRM");
            extent.setSystemInfo("Framework", "Selenium + TestNG");
            extent.setSystemInfo("Language", "Java 21");
            extent.setSystemInfo("Build Tool", "Maven");
        }

        return extent;
    }
}
