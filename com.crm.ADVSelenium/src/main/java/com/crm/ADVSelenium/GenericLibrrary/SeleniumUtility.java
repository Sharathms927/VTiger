package com.crm.ADVSelenium.GenericLibrrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumUtility {
	public void madimizeBrowser(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void implicitwait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void navigateToApplication(WebDriver driver, String url) {
		driver.get(url);
	}
	
	public void mouseHover(WebDriver driver, WebElement element) {
		Actions a = new Actions(driver);
		a.moveToElement(element).perform();
	}
	
	public void closeBrowser(WebDriver driver) {
	driver.quit();
	}
	
	public void selectOptionFromDrop(WebElement element,String text) {
		Select s= new Select(element);
		s.selectByContainsVisibleText(text);
		
	}
}
