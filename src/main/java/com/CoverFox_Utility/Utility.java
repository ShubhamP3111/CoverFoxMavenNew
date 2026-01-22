package com.CoverFox_Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.CoverFox_Base.Base;

public class Utility extends Base {

	public static String readDataFromProperties(String key) throws IOException {
		Properties prop = new Properties();
		FileInputStream propFile = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\main\\resources\\testData\\coverFox.properties");
		prop.load(propFile);
		String value = prop.getProperty(key);
		return value;
	}

	public static void explicitlyWaitForTextDisplayed(WebElement element, String msg) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(6000));
		wait.until(ExpectedConditions.textToBePresentInElement(element, msg));

	}

	public static void select(WebElement element, String msg) {
		Select s = new Select(element);
		s.selectByVisibleText(msg);

	}

	public static void explicitlyWaitForElementToBeVisible(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(6000));
		wait.until(ExpectedConditions.visibilityOf(element));

	}

	public static String readDataFromExcel(String sheet, int row, int cell)
			throws EncryptedDocumentException, IOException {
		FileInputStream testDataFile = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\test\\resources\\testCaseData\\CoverFoxTestData.xlsx");
		return WorkbookFactory.create(testDataFile).getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
	}

	public static String takesScreenshot(WebDriver driver) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		return ts.getScreenshotAs(OutputType.BASE64);
	}
}
