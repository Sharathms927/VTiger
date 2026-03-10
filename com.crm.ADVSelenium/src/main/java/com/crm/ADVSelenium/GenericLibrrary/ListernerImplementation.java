package com.crm.ADVSelenium.GenericLibrrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListernerImplementation extends Baseclass implements ITestListener{
	public ExtentTest test;
	public ExtentReports report;
	JavaUtility j = new JavaUtility();
	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
//		ITestListener.super.onTestStart(result);
		String menthodname = result.getName();
		test = report.createTest(menthodname);
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
//		ITestListener.super.onTestSuccess(result);
		String name = result.getName();
		test.log(Status.PASS, name+ "Passed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		test.log(Status.FAIL, name+ "failed");
		
		String timestamp = j.getDateAndTime("dd-MM-yyyy hh-mm-ss");
		TakesScreenshot t=(TakesScreenshot)driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/"+name+timestamp+".png");
		try {
			Files.copy(src, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
//		ITestListener.super.onTestSkipped(result);
		String name = result.getName();
		test.log(Status.SKIP, name+ "Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
//		ITestListener.super.onStart(context);
		String time = j.getDateAndTime("dd-MM-yyyy hh-mm-ss");
		
		ExtentSparkReporter reporter = new ExtentSparkReporter ("./ExtentReports/report"+time+".html");
		reporter.config().setDocumentTitle("Automation Report");
		reporter.config().setReportName("Vtiger Execution Report");
		reporter.config().setTheme(Theme.STANDARD);
		
		report=new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("url", "http://localhost:8888");
		report.setSystemInfo("Os", "Windows");
		report.setSystemInfo("browser", "chrome");
		report.setSystemInfo("TestEnginner", "Sharath");
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
//		ITestListener.super.onFinish(context);
		report.flush();
	}

}
