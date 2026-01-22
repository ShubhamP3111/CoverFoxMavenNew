package com.CoverFox_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.CoverFox_Utility.Utility;

public class CoverFoxHomePage {

	@FindBy(xpath = "//div[text()='Male']") private WebElement radioBtn;
	@FindBy(xpath="//button[@title='Get Started']") private WebElement getStartedBtn;
	
	public CoverFoxHomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void selectRadioBtn() {
		
		radioBtn.click();
	}
	
	public void clickOnGetStarted() {
		getStartedBtn.click();
	}
	
	
}
