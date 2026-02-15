package com.manoj.automation.stepdefinitions;


import org.testng.Assert;

import com.manoj.automation.test.ProductListingTest;

import io.cucumber.java.en.*;

public class ProdcutsListing {
	
	ProductListingTest productlistingtest=new ProductListingTest();
	
	@Then("User Verifies if Products are displayed in the application")
	public void user_verifies_if_products_are_displayed_in_the_application() {
		productlistingtest.verifyProductsExists();
		//Assert.fail();
	}

}
