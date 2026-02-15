package com.manoj.automation.utils;

import com.aventstack.extentreports.ExtentTest;

public class ExtentUtil {
	
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

}
