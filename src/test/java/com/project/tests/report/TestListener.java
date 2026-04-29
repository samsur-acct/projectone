package com.project.tests.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.project.framework.driver.DriverManager;
import com.project.framework.utils.ScreenshotUtil;
import org.junit.jupiter.api.extension.*;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class TestListener implements
        BeforeAllCallback,
        BeforeTestExecutionCallback,
        AfterTestExecutionCallback,
        AfterAllCallback {

    private static ExtentReports extent;
    private static ConcurrentMap<String, ExtentTest> map = new ConcurrentHashMap<>();

    @Override
    public void beforeAll(ExtensionContext context) {
        extent = ReportManager.getInstance();
        System.out.println(">>> REPORT INIT");
    }

    @Override
    public void beforeTestExecution(ExtensionContext context) {

        ExtentTest test = extent.createTest(context.getDisplayName());
        map.put(context.getUniqueId(), test);

        System.out.println(">>> TEST STARTED: " + context.getDisplayName());
    }

    @Override
    public void afterTestExecution(ExtensionContext context) {

        ExtentTest test = map.get(context.getUniqueId());
        Throwable error = context.getExecutionException().orElse(null);

        // CLEAN TEST NAME
        String testName = context.getDisplayName().replace("()", "");

        if (error != null) {

            var driver = DriverManager.getDriver();

            String absolutePath = ScreenshotUtil.capture(driver, testName);

            String relativePath = absolutePath.substring(
                    absolutePath.indexOf("screenshots"));

            test.fail(error)
                    .info("<a href='" + relativePath + "' target='_blank'>Open Full Screenshot</a>")
                    .info("<img src='" + relativePath + "' style='width:1000px;border:1px solid #ccc;' />");

            System.out.println(">>> TEST FAILED: " + testName);

        } else {

            test.pass("TEST PASSED");

            System.out.println(">>> TEST PASSED: " + testName);
        }
    }

    @Override
    public void afterAll(ExtensionContext context) {
        if (extent != null) {
            extent.flush();
        }
        System.out.println(">>> REPORT FLUSH");
    }
}