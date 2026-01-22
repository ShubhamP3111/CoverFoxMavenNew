package com.CoverFox_Listener;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.CoverFox_Base.Base;
import com.CoverFox_Utility.Utility;
import com.aventstack.extentreports.ExtentTest;


public class Listener extends Base implements ITestListener{
	
	
	@Override
	public void onTestSuccess(ITestResult result) {
		//result.getName();
		Reporter.log("TC is passed "+result.getName(), true);
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		String screenshot = Utility.takesScreenshot(driver);
		result.setAttribute("SCREENSHOT", screenshot);
		Reporter.log("TC is failed "+result.getName(), true);
		
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("TC is skipped "+result.getName(), true);
	}


}
