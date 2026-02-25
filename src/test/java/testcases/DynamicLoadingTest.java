package testcases;
import base.BaseTest;
import pages.DynamicLoadingPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class DynamicLoadingTest extends BaseTest {
    @Test
    public void validateDynamicLoading() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
        DynamicLoadingPage page = new DynamicLoadingPage(driver);
        page.clickStart();
        String text = page.getLoadedText();
        Assert.assertEquals(text, "Hello World!");
    }
}
