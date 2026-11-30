package org.hooks;

import org.utils.DriverFactory;
import org.utils.ExtentManager;
import org.utils.ScreenshotUtil;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

	ExtentReports extent =ExtentManager.getReport();
	static ExtentTest test;
	
	@Before
	public void setup(Scenario scenario) {
		DriverFactory.initDriver();
		
		test=extent.createTest(scenario.getName());
	}
	
	@After
	public void tearDown(Scenario scenario)throws Exception{
		
		if(scenario.isFailed()) {
			String path = ScreenshotUtil.captureScreenshot(scenario.getName());
			test.fail("Scenario Failed").addScreenCaptureFromPath(path);
		}
		else {
			test.pass("Scenario Passed");
		}
		DriverFactory.quitDriver();
		extent.flush();
	}
	
	
}
