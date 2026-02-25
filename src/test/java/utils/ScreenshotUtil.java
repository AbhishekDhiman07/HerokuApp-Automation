package utils;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
public class ScreenshotUtil {
    public static void takeScreenshot(WebDriver driver, String name) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            FileHandler.copy(source, new File("screenshots/" + name + ".png"));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
