package hooks;

import factory.DriverFactory;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Scenario;
import utils.ConfigReader;
import utils.ExtentManager;
import utils.ExtentTestManager;
import utils.ScreenshotUtil;
import com.aventstack.extentreports.Status;

public class Hooks {

    @BeforeAll
    public static void beforeAll() {
        ExtentManager.createInstance("target/ExtentReport.html");
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        String browser = ConfigReader.get("browser");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));
        DriverFactory.initDriver(browser, headless);
        ExtentTestManager.createTest(scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        try {
            // ✅ Take screenshot and attach as file (inline in ExtentReport)
            String screenshotPath = ScreenshotUtil.takeScreenshotFile(scenario.getName());
            if (screenshotPath != null) {
                ExtentTestManager.getTest().addScreenCaptureFromPath(screenshotPath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (scenario.isFailed()) {
            ExtentTestManager.getTest().log(Status.FAIL, "Scenario failed: " + scenario.getName());
        } else {
            ExtentTestManager.getTest().log(Status.PASS, "Scenario passed: " + scenario.getName());
        }

        DriverFactory.quitDriver();
    }

    @AfterAll
    public static void afterAll() {
        ExtentManager.getInstance().flush();
    }
}
