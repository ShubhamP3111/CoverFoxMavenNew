package com.CoverFox_POM;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.CoverFox_Utility.Utility;

public class CoverFoxAddressPage {
	
	@FindBy(xpath = "//input[contains(@placeholder,'6 Digit')]") private WebElement pinCode;
	@FindBy(xpath = "//input[contains(@placeholder,'mobile')]") private WebElement mobileNo;
	@FindBy(xpath = "//div[contains(text(),'Continue')]") private WebElement continueBtn ;
	
	public CoverFoxAddressPage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	
	public void enterPinAndMobile(String pin, String mobile) {
		Utility.explicitlyWaitForElementToBeVisible(pinCode);
		pinCode.sendKeys(pin);
		//Utility.explicitlyWaitForElementToBeVisible(mobileNo);
		mobileNo.sendKeys(mobile);
	}
	
	public void clickContinueBtn() {
		continueBtn.click();
	}
		
}
