package com.manoj.automation.stepdefinitions;

import org.testng.Assert;

import com.manoj.automation.pages.LoginFunctionalityPage;
import com.manoj.automation.utils.DriverManager;

import ConfigReader.ConfigReader;
import io.cucumber.java.en.*;

public class CommonSteps {
	
	LoginFunctionalityPage loginFunctionalityPage = new LoginFunctionalityPage();
	
	@Given("User opens Website")
	public void user_opens_website() {	
		DriverManager.getDriver().get(ConfigReader.getProperty("url"));
		//Assert.fail();
	 
	}
	
	@Then("User enters Username and Password")
	public void user_enters_username_and_password() {
		loginFunctionalityPage.Login(ConfigReader.getProperty("uname"),ConfigReader.getProperty("pass"));
	}
	
	@Then("User logs out from the application")
	public void user_logs_out_from_the_application() {
		loginFunctionalityPage.Logout();
	}

}
