package com.manoj.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class ProductsListingPage {
	
	
	@FindBy(xpath="//span[text()='Products']")
	WebElement ProductsPageTitle;
	
	@FindBy(xpath="//div[@class='inventory_list']")
	WebElement ProductsList;
	
	boolean status;
	
	public boolean verifyIfProductsExists() {
		 try {
		        return ProductsList.isDisplayed();
		    }
		    catch(Exception e) {
		        return false;
		    }
	}

}
