package com.inetBankingUtilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.ExtentSparkReporterConfig;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.inetBankingPageObjects.BaseClass;

public class Reporting implements ITestListener {

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

	// Initialize report
	private static synchronized void initReport() {
		if (extent != null)
			return;

		String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		String reportPath = System.getProperty("user.dir") + "/test-output/Report_" + timestamp + ".html";
		ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
		ExtentSparkReporterConfig config = spark.config();
		config.setTheme(Theme.DARK);
		config.setDocumentTitle("Test Report");
		config.setReportName("Automation Results");
		config.setEncoding("utf-8");

		extent = new ExtentReports();
		extent.attachReporter(spark);
		extent.setSystemInfo("Project", "InetBanking");
		extent.setSystemInfo("User", "Adil");
	}

	@Override
	public void onStart(ITestContext context) {
		initReport();
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest test = extent.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, "Test started");
		testThread.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		testThread.get().log(Status.PASS, "✅ Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ExtentTest test = testThread.get();
		test.log(Status.FAIL, "❌ Test Failed: " + result.getThrowable());

		try {
			WebDriver driver = BaseClass.driver;
			if (driver != null) {
				String screenshot = takeScreenshot(driver, result.getMethod().getMethodName());
				if (screenshot != null) {
					test.addScreenCaptureFromPath(screenshot, "Screenshot");
				}
			}
		} catch (Exception e) {
			test.log(Status.INFO, "Failed to capture screenshot: " + e.getMessage());
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		testThread.get().log(Status.SKIP, "⚠️ Test Skipped");
	}

	@Override
	public void onFinish(ITestContext context) {
		if (extent != null)
			extent.flush();
	}

	// Helper - capture screenshot
	private String takeScreenshot(WebDriver driver, String methodName) {
		try {
			File dir = new File(System.getProperty("user.dir") + "/test-output/screenshots");
			dir.mkdirs();
			String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			File dest = new File(dir, methodName + "_" + timestamp + ".png");
			Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);

			return dest.getAbsolutePath();
		} catch (IOException e) {
			return null;
		}
	}
}
