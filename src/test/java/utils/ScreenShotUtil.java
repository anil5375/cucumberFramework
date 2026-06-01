package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

import static org.apache.commons.io.FileUtils.*;
import static org.openqa.selenium.OutputType.*;

public class ScreenShotUtil {
    public static void captureScreenshot(WebDriver driver, String fileName) {

        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(FILE);

        File dest = new File("screenshots/" + fileName + ".png");

        try {
            copyFile(src, dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
