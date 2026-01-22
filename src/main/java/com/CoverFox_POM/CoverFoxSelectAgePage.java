package com.CoverFox_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.CoverFox_Utility.Utility;

public class CoverFoxSelectAgePage {
	
	@FindBy(xpath = "//select[@id='Age-You']") private WebElement selectAge;
	@FindBy(xpath = "//div[contains(text(),'Next')]") private WebElement nextBtn;

	public CoverFoxSelectAgePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void select(String age) {
		Utility.explicitlyWaitForElementToBeVisible(selectAge);
		Utility.select(selectAge, age);
		nextBtn.click();	
	}
}
