package com.manoj.automation.test;

import com.manoj.automation.pages.ProductsListingPage;
import com.manoj.automation.stepdefinitions.ProdcutsListing;
import com.manoj.automation.utils.ExtentUtil;

public class ProductListingTest {
	
	ProductsListingPage productlistingpage=new ProductsListingPage();
	
	public void verifyProductsExists() {
		try {
			 if(productlistingpage.verifyIfProductsExists()) {
				 ExtentUtil.getTest().pass("Login successful");
			    }
		}
		catch(Exception e) {
			e.printStackTrace();
			ExtentUtil.getTest().fail("Login successful");
		}
	}
}
