package org.utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

	public static WebDriver driver;
	
	public static void initDriver() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	public static WebDriver getDriver() {
		
		return driver;
	}
	
	public static void quitDriver() {
		
		if(driver!=null)
			driver.quit();
	}
	
}
