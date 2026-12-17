package utils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.*;
import com.google.common.io.Files;

public class TimestampScreenshotUtil {

    public static void captureScreenshot(WebDriver driver)  throws IOException {

        String timestamp = LocalDateTime.now().toString().replace(":","-");
    	
        File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File destination = new File("Screenshots/" + timestamp + ".png");
        Files.copy(source, destination);
    }
}