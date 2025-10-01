package com.inetBankingTestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.inetBankingPageObjects.AddNewCustomer;
import com.inetBankingPageObjects.BaseClass;
import com.inetBankingPageObjects.LoginPage;

public class TC_AddNewCustomer_003 extends BaseClass {
	@Test
	public void addNewCustomer() throws Exception {
		LoginPage lp = new LoginPage(driver);
		
		lp.setUserName(username);
		lp.setPassword(password);
		lp.clickLogin();
		logger.info("login complete");
		
		AddNewCustomer ac = new AddNewCustomer(driver);
		ac.clickNewCustomer();
		logger.info("Filling the form");
		ac.enterCustomerName("Test");

		ac.selectGender();

		ac.enterDOB("13", "12", "1999");

		ac.enterAddress("city center, near clock tower");

		ac.enterCity("Banglore");

		ac.enterState("karnataka");

		ac.enterPin("000000");

		ac.enterphn("9999999999");

		ac.enterEmail("test1@gmail.com");

		ac.clickSubmit();


		boolean success = driver.getPageSource().contains("Customer Registration Successfully!!!");
		if (success) {
			Assert.assertTrue(success, "Customer is added");
			captureScreenShot(driver, "AddNewCustomer_TC003");

		} else {
			Assert.assertTrue(success, "Customer is not added");

		}

	}

}
