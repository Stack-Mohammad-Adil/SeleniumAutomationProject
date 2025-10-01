package com.inetBankingPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddNewCustomer {
	WebDriver driver;

	public AddNewCustomer(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[normalize-space()='New Customer']")
	WebElement newCustomerBtn;

	@FindBy(xpath = "//p[@class='heading3']")
	WebElement verifyPage;

	@FindBy(xpath = "//input[@name='name']")
	WebElement custNameTxtBox;

	@FindBy(xpath = "(//input[@name='rad1'])[1]") // for Male index is 1
	WebElement genderRadioBtn;

	@FindBy(xpath = "//input[@id='dob']")
	WebElement dobTxt;

	@FindBy(xpath = "//textarea[@name='addr']")
	WebElement addressTxt;

	@FindBy(xpath = "//input[@name='city']")
	WebElement cityTxt;

	@FindBy(xpath = "//input[@name='state']")
	WebElement stateTxt;

	@FindBy(xpath = "//input[@name='pinno']")
	WebElement pinTxt;

	@FindBy(xpath = "//input[@name='telephoneno']")
	WebElement phnTxt;

	@FindBy(xpath = "//input[@name='emailid']")
	WebElement emailTxt;

	@FindBy(xpath = "//input[@name='sub']")
	WebElement submitBtn;

	public void clickNewCustomer() {
		newCustomerBtn.click();
	}

	public String getPageHeading() {
		return verifyPage.getText();
	}

	public void enterCustomerName(String name) {
		custNameTxtBox.sendKeys(name);
	}

	public void selectGender() {
		genderRadioBtn.click();
	}

	public void enterDOB(String day, String month, String year) {
		dobTxt.sendKeys(day);
		dobTxt.sendKeys(month);
		dobTxt.sendKeys(year);
	}

	public void enterAddress(String address) {
		addressTxt.sendKeys(address);
	}

	public void enterCity(String city) {
		cityTxt.sendKeys(city);
	}

	public void enterState(String state) {
		stateTxt.sendKeys(state);
	}

	public void enterPin(String pin) {
		pinTxt.sendKeys(String.valueOf(pin));
	}

	public void enterphn(String phn) {
		phnTxt.sendKeys(String.valueOf(phn));
	}

	public void enterEmail(String email) {
		emailTxt.sendKeys(email);
	}

	public void clickSubmit() {
		submitBtn.click();
	}

}
