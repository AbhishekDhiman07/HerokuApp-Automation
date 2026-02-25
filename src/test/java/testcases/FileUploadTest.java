package testcases;

import base.BaseTest;
import pages.FileUploadPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.File;

public class FileUploadTest extends BaseTest {

    @Test
    public void validateFileUpload() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/upload");
        FileUploadPage uploadPage = new FileUploadPage(driver);

        File file = new File("upload_test.txt");
        uploadPage.uploadFile(file.getAbsolutePath());

        // --- ADD THIS LINE TO SLOW IT DOWN ---
        // This pauses the browser for 5 seconds so you can see the result
        Thread.sleep(5000); 

        String actualFileName = uploadPage.getUploadedFileName();
        Assert.assertEquals(actualFileName, "upload_test.txt");
    }
}