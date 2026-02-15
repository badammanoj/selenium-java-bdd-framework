package com.manoj.automation.hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.manoj.automation.utils.DriverManager;
import com.manoj.automation.utils.ExtentManager;
import com.manoj.automation.utils.ExtentUtil;
import com.manoj.automation.utils.ScreenshotUtil;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	

    private static ExtentReports extent =ExtentManager.getInstance();
    //private static ThreadLocal<ExtentTest> test =new ThreadLocal<>();
	
    @Before
    public void setup(Scenario scenario) {
        DriverManager.initDriver();
        ExtentTest extentTest = extent.createTest(scenario.getName());
        ExtentUtil.setTest(extentTest);
    }

    @After
    public void tearDown(Scenario scenario) {
    	 if(ExtentUtil.getTest() == null) {
             System.out.println("ExtentTest NOT initialized for: "
                 + scenario.getName());
             DriverManager.quitDriver();
             return;
         }

         if(scenario.isFailed()) {

             byte[] screenshot =
                 ScreenshotUtil.captureScreenshot();

             if(screenshot != null) {
                 scenario.attach(
                     screenshot,
                     "image/png",
                     scenario.getName()
                 );
             }

             String path = System.getProperty("user.dir")
                     + "/reports/"
                     + scenario.getName().replaceAll(" ", "_")
                     + ".png";

             ScreenshotUtil.saveScreenshotToFile(screenshot,path);

             ExtentUtil.getTest().fail(
                 "Test Failed",
                 MediaEntityBuilder
                     .createScreenCaptureFromPath(path)
                     .build()
             );

         } else {

             ExtentUtil.getTest().pass("Test Passed");
         }

         extent.flush();
         DriverManager.quitDriver();
     
    }
    	

}
