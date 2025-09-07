package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extent;

    public static void createInstance(String fileName) {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter(fileName);
            spark.config().setDocumentTitle("DemoWebShop Automation Report");
            spark.config().setReportName("DemoWebShop - Cucumber Test Report");
            spark.config().setTheme(Theme.STANDARD);
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Author", "Shreyas N Athreya");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Application", "DemoWebShop");
            extent.setSystemInfo("Browser", ConfigReader.get("browser"));
        }
    }

    public static ExtentReports getInstance() {
        return extent;
    }

    public static ExtentReports get() {
        if (extent == null) {
            createInstance("target/ExtentReport.html");
        }
        return extent;
    }
}
