package com.manoj.automation.utils;

import java.io.File;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenshotUtil {
	
	public static byte[] captureScreenshot() {

        try {
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
            return ts.getScreenshotAs(OutputType.BYTES);
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public static void saveScreenshotToFile(byte[] screenshot, String path) {

        try {
            Files.write(new File(path).toPath(), screenshot);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
