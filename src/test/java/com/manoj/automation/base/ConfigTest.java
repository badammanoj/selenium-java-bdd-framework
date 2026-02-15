package com.manoj.automation.base;

import com.manoj.automation.utils.DriverManager;

import ConfigReader.ConfigReader;

public class ConfigTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println(ConfigReader.getProperty("browser"));
	     System.out.println(ConfigReader.getProperty("url"));
	     
	        DriverManager.initDriver();

	        DriverManager.getDriver().get(ConfigReader.getProperty("url"));

	        try {
	            Thread.sleep(3000);
	        } catch(Exception e) {}

	        DriverManager.quitDriver();
	}

}
