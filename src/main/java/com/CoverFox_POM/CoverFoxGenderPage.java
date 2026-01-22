package com.CoverFox_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.CoverFox_Utility.Utility;

public class CoverFoxGenderPage {
	
	@FindBy(xpath = "//div[contains(text(),'Male')]") private WebElement maleBtn;
	@FindBy(xpath="//div[contains(text(),'You')]") private WebElement youBtn;
	@FindBy(xpath = "//div[contains(text(),'Next')]") private WebElement nextBtn;
	
	public CoverFoxGenderPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void clickNext() {
		Utility.explicitlyWaitForElementToBeVisible(nextBtn);
		nextBtn.click();
	}

}
