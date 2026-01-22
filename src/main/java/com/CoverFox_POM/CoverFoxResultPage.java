package com.CoverFox_POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.CoverFox_Utility.Utility;

public class CoverFoxResultPage {

	@FindBy(xpath = "//div[contains(text(),'matching Health Insurance Plans')]")
	private WebElement totalPlans;
	@FindBy(xpath = "//div[@class='plan-card-container']")
	private List<WebElement> displayedPlans;

	public CoverFoxResultPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public int getPlanNumberFromText() throws InterruptedException {
		Utility.explicitlyWaitForTextDisplayed(totalPlans, "48");
		String[] text = totalPlans.getText().split(" ");
		return Integer.parseInt(text[0]);
	}

	public int getPlanNumberFromPlanCard() throws InterruptedException {
		return displayedPlans.size();
	}

}
