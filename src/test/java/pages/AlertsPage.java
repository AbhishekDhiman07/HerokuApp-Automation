package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class AlertsPage {
    WebDriver driver;
    private By jsAlertButton = By.xpath("//button[text()='Click for JS Alert']");
    private By resultText = By.id("result");
    public AlertsPage(WebDriver driver) { this.driver = driver; }
    public void triggerAlert() { driver.findElement(jsAlertButton).click(); }
    public void acceptAlert() { driver.switchTo().alert().accept(); }
    public String getResultText() { return driver.findElement(resultText).getText(); }
}
