package com.manoj.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/resources/features/productsListing.feature",
	    glue = {"com.manoj.automation.stepdefinitions","com.manoj.automation.hooks"},
	    plugin = {"pretty","html:target/cucumber-report.html"})

public class ProductsListing extends AbstractTestNGCucumberTests {

}
