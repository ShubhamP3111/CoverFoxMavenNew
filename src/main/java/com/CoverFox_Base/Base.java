package com.CoverFox_Base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.CoverFox_Utility.Utility;

public class Base {

	public static WebDriver driver;

	public void launchBrowser() throws IOException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(Utility.readDataFromProperties("url"));
		// driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));

	}

	public void quitBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}

}
