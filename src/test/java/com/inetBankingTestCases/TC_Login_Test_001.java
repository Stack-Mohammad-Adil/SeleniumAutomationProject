package com.inetBankingTestCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.inetBankingPageObjects.BaseClass;
import com.inetBankingPageObjects.LoginPage;

public class TC_Login_Test_001 extends BaseClass {
	@Test
	public void loginTest() throws IOException {

		LoginPage lp = new LoginPage(driver);
		lp.setUserName(username);
		logger.info("user name entered");
		lp.setPassword(password);
		logger.info("password entered");
		lp.clickLogin();

		if (driver.getTitle().equals("GTPL Bank Manager HomePage")) {
			Assert.assertTrue(true, "tile is as expected");
			captureScreenShot(driver, "loginTest");
		} else {
			Assert.assertTrue(false, "tile doen't match");
		}
	}

}
