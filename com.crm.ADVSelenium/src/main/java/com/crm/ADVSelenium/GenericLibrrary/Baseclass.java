package com.crm.ADVSelenium.GenericLibrrary;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import objectRepository.HomePage;
import objectRepository.LoginPage;

public class Baseclass {
	public static WebDriver driver;
	Fileutility f = new Fileutility();
	SeleniumUtility s=new SeleniumUtility();
	@BeforeSuite
	public void databaseconnection() {
		Reporter.log("database connected successfully",true);
	}
	
	@BeforeTest
	public void launchBrowser() throws IOException {
		driver=new ChromeDriver();
		
		s.madimizeBrowser(driver);
		//driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		s.implicitwait(driver);
		Fileutility f = new Fileutility();
		String URL = f.readDataFromPropertyFile("url");
		//driver.get(URL);
		s.navigateToApplication(driver, URL);
		Reporter.log("browser launched and navigated to VTiger",true);
	}
	@BeforeMethod
	public void loginVTiger() throws IOException {
		String un = f.readDataFromPropertyFile("username");
		LoginPage lp=new LoginPage(driver);
		lp.getUntx().sendKeys(un);
		//driver.findElement(By.name("user_name")).sendKeys(un);
		String pw = f.readDataFromPropertyFile("password");
		//driver.findElement(By.name("user_password")).sendKeys(pw);
		lp.getPwtx().sendKeys(pw);
		//driver.findElement(By.id("submitButton")).click();
		lp.getLgtx().click();
		Reporter.log("logged in successfully",true);
	}
	@AfterMethod
	public void logoutFromVtiger() {
		//WebElement element = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		HomePage hp=new HomePage(driver);
		WebElement element =hp.getProfileelement();
		s.mouseHover(driver, element);
		Actions a=new Actions(driver);
		a.moveToElement(element).perform();
		//driver.findElement(By.xpath("//a[text()='Sign Out']")).click();
		hp.getSignoutlink().click();
		Reporter.log("logged out successfully",true);
	}
	@AfterTest
	public void closeBrowser() {
		//driver.quit();
		s.closeBrowser(driver);
		Reporter.log("browser closed successfully",true);
	}
	@AfterSuite
	public void disconnectWithDataBase() {
		Reporter.log("database disconnected successfully",true);
	}

}
