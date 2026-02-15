package com.manoj.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.manoj.automation.utils.DriverManager;

public class LoginFunctionalityPage {
	
	 WebDriver driver;

	 public LoginFunctionalityPage() {
	        this.driver = DriverManager.getDriver();
	        PageFactory.initElements(driver, this);
	    }
	 
	 
	 @FindBy(xpath="//input[@id='user-name']")
	 WebElement username;
	 
	 @FindBy(xpath="//input[@id='password']")
	 WebElement password;
	 
	 @FindBy(xpath="//input[@id='login-button']")
	 WebElement loginbutton;
	 
	 @FindBy(xpath="//button[text()='Open Menu']")
	 WebElement HamburgerMenu;
	 
	 @FindBy(xpath="//a[text()='Logout']")
	 WebElement Logout;
	 
	 public void Login(String Username, String Password) {
		 username.sendKeys(Username);
		 password.sendKeys(Password);
		 loginbutton.click();
	 }
	 
	 public void Logout() {
		 try {
			 HamburgerMenu.click();
			 Thread.sleep(2000);
			 Logout.click();
		 }
		 catch(Exception e) {
			 e.printStackTrace();
		 }

	 }
	 

}
