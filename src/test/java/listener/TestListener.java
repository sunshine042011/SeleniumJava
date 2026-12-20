package listener;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;
import utils.Log;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.createInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        Log.info("=== Suite Started: " + context.getName() + " ===");
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Log.info("[STARTED] " + testName);
        test.set(extent.createTest(testName));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Log.info("[PASSED] " + testName);
        test.get().log(Status.PASS, "Test Passed: " + testName);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Log.error("[FAILED] " + testName + " - " + result.getThrowable());
        test.get().fail(result.getThrowable());

        Object testInstance = result.getInstance();
        WebDriver driver = ((BaseTest) testInstance).getDriver();

        if (driver != null) {
            String screenshotPath = ScreenshotUtil.takeScreenshot(driver, testName);
            test.get().addScreenCaptureFromPath("../../" + screenshotPath);
            Log.info("Screenshot saved: " + screenshotPath);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Log.warn("[SKIPPED] " + testName);
        test.get().log(Status.SKIP, "Test Skipped: " + testName);
    }

    @Override
    public void onFinish(ITestContext context) {
        Log.info("=== Suite Finished: " + context.getName() + " ===");
        if (extent != null) {
            extent.flush();
        }
    }
}