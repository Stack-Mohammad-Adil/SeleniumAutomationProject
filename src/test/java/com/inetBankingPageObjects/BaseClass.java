package com.inetBankingPageObjects;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.inetBankingUtilities.ReadConfig;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	ReadConfig rc = new ReadConfig();

	public String BaseUrl = rc.getapplicationURL();
	public String username = rc.getUserName();
	public String password = rc.getPassword();
	public static WebDriver driver;
	protected final Logger logger = LogManager.getLogger(getClass());

	@Parameters("browser") // browser name is being passed from testNG.xml file
	@BeforeClass
	public void setup(String br) {

		if (br.equalsIgnoreCase("Chrome")) {
			logger.info("========Chrome browser started========");
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.get(BaseUrl);
			logger.info("========Url Launched========");
		} else if (br.equalsIgnoreCase("firefox")) {
			logger.info("========Firfox browser started=======");
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			driver.get(BaseUrl);
		} else if (br.equalsIgnoreCase("ie")) {
			logger.info("========Internet Explorer started=======");
			WebDriverManager.iedriver().setup();
			driver = new FirefoxDriver();
			driver.get(BaseUrl);
		}
		driver.manage().window().maximize();

	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			logger.info("========Closing the webdriver========");
			driver.quit();
		}
	}

	public static WebElement waitForElement(WebDriver driver, int duration, String xpath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(duration));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		return element;
	}

	public void captureScreenShot(WebDriver driver, String testName) throws IOException {
		File dir = new File(System.getProperty("user.dir") + "/screenshots");
		if (!dir.exists()) {
			dir.mkdirs();
		}

		// Take screenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);

		// Add timestamp
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		File target = new File(dir, testName + "_" + timestamp + ".png");

		FileUtils.copyFile(source, target);
		System.out.println("Screenshot saved: " + target.getAbsolutePath());
	}
	// Wait for element to be visible
	public static WebElement waitForElementVisible(WebDriver driver, By locator, int timeoutSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	// Wait for element to be clickable
	public static WebElement waitForElementClickable(WebDriver driver, By locator, int timeoutSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	    return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	// Wait for text to be present in element
	public static boolean waitForText(WebDriver driver, By locator, String text, int timeoutSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	    return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
	}

	// Wait for alert to be present
	public static boolean waitForAlert(WebDriver driver, int timeoutSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	    return wait.until(ExpectedConditions.alertIsPresent()) != null;
	}

}
