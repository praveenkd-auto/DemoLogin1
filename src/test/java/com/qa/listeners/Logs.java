package com.qa.listeners;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.qa.base.TestBase1;

public class Logs implements ITestListener {

    public ExtentSparkReporter esr;
    public ExtentReports er;
    public ExtentTest et;

    @Override
    public void onStart(ITestContext context) {
        esr = new ExtentSparkReporter(
                System.getProperty("user.dir") + "/Reports/report1.html");

        esr.config().setDocumentTitle("Automation Report");
        esr.config().setReportName("Functional Testing");
        esr.config().setTheme(Theme.DARK);

        er = new ExtentReports();
        er.attachReporter(esr);
        
        er.setSystemInfo("Tester", "Prashant");
        er.setSystemInfo("OS", System.getProperty("os.name"));
        er.setSystemInfo("Browser", "Chrome");
        er.setSystemInfo("Environment", "QA");
        er.setSystemInfo("Computer Name", "Local");

        System.out.println("=== Test Suite started: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        et = er.createTest(result.getMethod().getMethodName());
        System.out.println(">>> Test started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        et.log(Status.PASS, "Test case passed");
        System.out.println("+++ Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        et.log(Status.FAIL, result.getThrowable());

        System.out.println("XXX Test Failed: " + result.getMethod().getMethodName());
        System.out.println("Reason: " + result.getThrowable());

        WebDriver driver = null;
        try {
            driver = ((TestBase1) result.getInstance()).driver;
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (driver != null) {
            try {
                String timestamp = result.getMethod().getMethodName()
                        + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                FileHandler.copy(src, new File("./Screenshot/" + timestamp + ".png"));

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        et.log(Status.SKIP, "Test case skipped");
        System.out.println("--- Test Skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        er.flush();
        System.out.println("=== Test Suite finished: " + context.getName());
    }
}
