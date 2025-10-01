package com.inetBankingPageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "uid")
	WebElement userNameText;

	@FindBy(name = "password")
	WebElement passwordText;

	@FindBy(name = "btnLogin")
	WebElement loginbtn;

	@FindBy(xpath = "//a[normalize-space()='Log out']")
	WebElement logoutbtn;

	public void setUserName(String userName) {
		
		try {
			userNameText.sendKeys(userName);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void setPassword(String passWord) {
		try {
			passwordText.sendKeys(passWord);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void clickLogin() {
		try {
			loginbtn.click();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void clickLogout() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
		wait.until(ExpectedConditions.visibilityOf(logoutbtn));
		logoutbtn.click();
		}catch (Exception e) {
			 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", logoutbtn);// TODO: handle exception
			 System.out.println("Unable to locate Logout Button" +e.getStackTrace());
		}
	}
	

}
