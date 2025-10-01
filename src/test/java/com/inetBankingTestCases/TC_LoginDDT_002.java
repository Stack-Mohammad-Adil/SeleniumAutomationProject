package com.inetBankingTestCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.inetBankingPageObjects.BaseClass;
import com.inetBankingPageObjects.LoginPage;
import com.inetBankingTestData.ExcelUtils;

public class TC_LoginDDT_002 extends BaseClass {

	@Test(dataProvider = "excelData")
	public void loginDDT(String user, String pwd) throws IOException {
		LoginPage lp = new LoginPage(driver);
		lp.setUserName(user);
		logger.info("username provided");
		lp.setPassword(pwd);
		logger.info("password provided");
		lp.clickLogin();
		if (isAlertPresent() == true) {
			String alertText = driver.switchTo().alert().getText();
			logger.info(alertText);
			logger.warn("Login failed");
			driver.switchTo().alert().accept();
			driver.switchTo().defaultContent();
			Assert.fail("Login failed with invalid credentials");
		} else {

			logger.info("Login successful");
			lp.clickLogout();
			String alertText = driver.switchTo().alert().getText();
			logger.info(alertText);
			driver.switchTo().alert().accept();
			captureScreenShot(driver, "loginDDT");
			driver.switchTo().defaultContent();
			Assert.assertTrue(true, "Login passed");
		}

	}

	public boolean isAlertPresent() {
		try {

			driver.switchTo().alert();

			return true;
		} catch (Exception e) {
			return false;// TODO: handle exception
		} // Check if alert is there
	}

	@DataProvider(name = "excelData")
	public Object[][] getData() {
		ExcelUtils excel = new ExcelUtils("src/test/resources/LoginData.xlsx", "Sheet1");
		int rowCount = excel.getRowCount();
		int colCount = excel.getCellCount(0); // from header row

		Object[][] Logindata = new Object[rowCount - 1][colCount];

		for (int i = 1; i < rowCount; i++) {
			for (int j = 0; j < colCount; j++) {
				Logindata[i - 1][j] = excel.getCellData(i, j);
			}
		}
		return Logindata;
	}

}
