package org.utils;

import java.io.File;

import java.nio.file.*;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

//import com.google.common.io.Files;

public class ScreenshotUtil {

	public static String captureScreenshot(String scenario) {
		try {
			File f= new File("Reports/Screenshots");
			if(!f.exists()) {
				f.mkdirs();
			}
			TakesScreenshot ts= (TakesScreenshot)DriverFactory.getDriver();
			File screenshot=ts.getScreenshotAs(OutputType.FILE);
			String path="Reports/Screenshots"+scenario+".png";
			
			Files.copy(screenshot.toPath(),new File(path).toPath(),StandardCopyOption.REPLACE_EXISTING);
			
			return path;
			
		}catch(Exception e) {
			e.printStackTrace();
			return "";
		}
		
	}
	
	
}
