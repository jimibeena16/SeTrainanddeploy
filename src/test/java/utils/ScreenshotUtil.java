package utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.*;
import com.google.common.io.Files;

public class ScreenshotUtil {

    public static void captureScreenshot(WebDriver driver, String fileName) throws IOException {

        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destination =  new File("Screenshots/" + fileName + ".png");
        Files.copy(source, destination);

        System.out.println("Screenshot Saved");
    }
}