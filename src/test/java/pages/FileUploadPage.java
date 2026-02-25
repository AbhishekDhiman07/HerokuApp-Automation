package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class FileUploadPage {
    WebDriver driver;
    public FileUploadPage(WebDriver driver) { this.driver = driver; }
    private By fileInput = By.id("file-upload");
    private By uploadButton = By.id("file-submit");
    private By uploadedFileName = By.id("uploaded-files");
    public void uploadFile(String filePath) {
        driver.findElement(fileInput).sendKeys(filePath);
        driver.findElement(uploadButton).click();
    }
    public String getUploadedFileName() { return driver.findElement(uploadedFileName).getText(); }
}
