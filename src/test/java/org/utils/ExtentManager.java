package org.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	public static ExtentReports extent;
	public static ExtentReports getReport() {
		
		if(extent==null) {
			
			String reportName = "Reports/ExtentReport_"+System.currentTimeMillis()+".html" ;
			ExtentSparkReporter spark = new ExtentSparkReporter(reportName);
			
			spark.config().setReportName("Automation Report");
			spark.config().setDocumentTitle("ExecutionReport");
			
			extent= new  ExtentReports();
			extent.attachReporter(spark);
			
			
		}
		return extent;
		
		
	}
	
}
