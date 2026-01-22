package com.CoverFoxTest;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.CoverFox_Base.Base;
import com.CoverFox_POM.CoverFoxAddressPage;
import com.CoverFox_POM.CoverFoxGenderPage;
import com.CoverFox_POM.CoverFoxHomePage;
import com.CoverFox_POM.CoverFoxResultPage;
import com.CoverFox_POM.CoverFoxSelectAgePage;
import com.CoverFox_Utility.Utility;

public class CoverFoxTestUsingTestNG extends Base {
	CoverFoxHomePage coverFoxHomePage;
	CoverFoxGenderPage coverFoxGenderPage;
	CoverFoxAddressPage coverFoxAddressPage;
	CoverFoxSelectAgePage coverFoxSelectAgePage;
	CoverFoxResultPage coverFoxResultPage;
	public static Logger logger;

	@BeforeClass
	public void OpenBrowser() throws IOException {
		logger = Logger.getLogger("CoverFox");
		PropertyConfigurator.configure("log4j.properties");
		logger.info("Begin Testing for CoverFox");
		
		launchBrowser();
		logger.info("Launching Browser");
		
		coverFoxHomePage = new CoverFoxHomePage(driver);
		coverFoxGenderPage = new CoverFoxGenderPage(driver);
		coverFoxAddressPage = new CoverFoxAddressPage(driver);
		coverFoxSelectAgePage = new CoverFoxSelectAgePage(driver);
		coverFoxResultPage = new CoverFoxResultPage(driver);

	}

	@BeforeMethod
	public void preConditions() throws EncryptedDocumentException, IOException {
		coverFoxHomePage.clickOnGetStarted();
		logger.info("Click on get started button & Navigate to next Page");
		
		coverFoxGenderPage.clickNext();
		logger.info("Select Gender & Click Next");
		
		coverFoxSelectAgePage.select(" 22 years ");
		logger.info("Select Age");
		
		coverFoxAddressPage.enterPinAndMobile(Utility.readDataFromExcel("Sheet1", 1, 2), Utility.readDataFromExcel("Sheet1", 1, 1));
		logger.info("Enter pincode and mobile number");
		
		coverFoxAddressPage.clickContinueBtn();
		logger.info("Click on Continue Button");
		

	}

	@Test
	public void validateResults() throws InterruptedException {
	
		
		int planNoFromText= coverFoxResultPage.getPlanNumberFromText();
		int planNoFromCards = coverFoxResultPage.getPlanNumberFromPlanCard();
		//Assert.fail();
		logger.info("Validating coverFoxPlans");
		Assert.assertEquals(planNoFromText, planNoFromCards, "TC is Failed");
		
	}
	
	@AfterMethod(alwaysRun = true)
	public void closeBrowser() {
		
		logger.info("Closing Browser");
		quitBrowser();
	}

}
