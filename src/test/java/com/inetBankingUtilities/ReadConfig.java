package com.inetBankingUtilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {

	Properties pro;

	public ReadConfig() {
		File src = new File(".\\configuration\\config.properties");
		try {
			FileInputStream fis = new FileInputStream(src);
			pro = new Properties();
			pro.load(fis);
		} catch (Exception e) {
			System.out.println("Exception is " + e.getMessage());// TODO: handle exception
		}
	}

	public String getapplicationURL() {
		String url = pro.getProperty("BaseUrl");
		return url;

	}

	public String getUserName() {
		String userName = pro.getProperty("username");
		return userName;

	}

	public String getPassword() {
		String password = pro.getProperty("password");
		return password;
	}

	public String getBrowserName() {

		return pro.getProperty("browsername");
	}
	
}
