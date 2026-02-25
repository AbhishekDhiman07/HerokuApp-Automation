package testcases;
import base.BaseTest;
import pages.AlertsPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class AlertsTest extends BaseTest {
    @Test
    public void validateJSAlert() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        AlertsPage alertsPage = new AlertsPage(driver);
        alertsPage.triggerAlert();
        Thread.sleep(2000); // Wait so you can see the alert pop up
        alertsPage.acceptAlert();
        Assert.assertEquals(alertsPage.getResultText(), "You successfully clicked an alert");
    }
}
