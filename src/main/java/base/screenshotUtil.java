package base;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.apache.commons.io.FileUtils;

public class screenshotUtil {

    public static void takeScreenshot(WebDriver driver, String stepName) {
    	Date now = new Date(); 
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss"); 
    	String timestamp = sdf.format(now); 
    	String fileName = stepName + "_" + timestamp + ".png";

        String dirPath = System.getProperty("user.dir") + "/screenshots/";


        File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        try {
            File destFile = new File(dirPath + fileName);
            FileUtils.copyFile(screenshotFile, destFile);
            System.out.println("✅ Screenshot saved: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("❌ Failed to save screenshot: " + e.getMessage());
        }
    }
}

