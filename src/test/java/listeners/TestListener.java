package listeners;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import base.BaseTest;
import utils.ScreenshotUtil;
import org.testng.*;
import java.text.SimpleDateFormat;
import java.util.Date;
public class TestListener implements ITestListener {
    private static ExtentReports extent = new ExtentReports();
    private static ExtentTest test;
    public void onStart(ITestContext context) {
        extent.attachReporter(new ExtentSparkReporter("reports/ExecutionReport.html"));
    }
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
        String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        ScreenshotUtil.takeScreenshot(BaseTest.driver, result.getName() + "_" + time);
        test.addScreenCaptureFromPath("../screenshots/" + result.getName() + "_" + time + ".png");
    }
    public void onTestFailure(ITestResult result) {
        test.fail(result.getThrowable());
        String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        ScreenshotUtil.takeScreenshot(BaseTest.driver, result.getName() + "_Fail_" + time);
        test.addScreenCaptureFromPath("../screenshots/" + result.getName() + "_Fail_" + time + ".png");
    }
    public void onFinish(ITestContext context) { extent.flush(); }
}
