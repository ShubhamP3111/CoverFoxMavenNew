package com.CoverFox_Listener;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.CoverFox_Base.Base;
import com.CoverFox_Utility.Utility;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

    private static ExtentReports extent; 
    
    private ExtentReporterNG() {
    	//prevent external instantiation
    }
    
    public static ExtentReports getExtentReport() {
        if (extent == null) {
        	String timeStamp= new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
            ExtentSparkReporter spark =
                new ExtentSparkReporter(System.getProperty("user.dir")
                        + "/reports/ExtentReport"+timeStamp+".html");

            spark.config().setReportName("Automation Test Report");
            spark.config().setDocumentTitle("Test Execution Results");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Project", "CoverFox");
            extent.setSystemInfo("Tester", "QA Team");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java", System.getProperty("java.version"));
            
        }
        return extent;
    }
}