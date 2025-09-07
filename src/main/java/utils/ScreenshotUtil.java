package utils;

import factory.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    // ✅ Save screenshot to file and return the path
    public static String takeScreenshotFile(String scenarioName) {
        try {
            File src = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);

            String ts = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String safeName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_");

            String dir = "target/screenshots";
            File outDir = new File(dir);
            if (!outDir.exists()) outDir.mkdirs();

            String path = dir + File.separator + safeName + "_" + ts + ".png";
            File dest = new File(path);

            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return dest.getAbsolutePath();

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
