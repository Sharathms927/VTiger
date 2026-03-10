package ComcrmAdveleniumOrganization;

import java.io.IOException;
import java.net.http.WebSocket;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.crm.ADVSelenium.GenericLibrrary.Baseclass;
import com.crm.ADVSelenium.GenericLibrrary.Fileutility;
import com.crm.ADVSelenium.GenericLibrrary.ListernerImplementation;
import com.crm.ADVSelenium.GenericLibrrary.SeleniumUtility;

import objectRepository.HomePage;
import objectRepository.OrganizationPage;
@Listeners(ListernerImplementation.class)
public class CreateOrganization extends Baseclass {
	@Test
	public void createOrganization() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage hp= new HomePage(driver);
		hp.getOrganizationslink().click();
		OrganizationPage op = new OrganizationPage(driver);
		op.getPlusicon().click();
		Fileutility f =new Fileutility();
		String expected = "creating new Organization";
		String Actual = driver.findElement(By.xpath("//span[text()='Creating New Organization']")).getText();
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(Actual, expected);
		Reporter.log("Create organization page validated successfully", true);
		String name = f.readDataFromExcel("OrganizationData", 1, 1);
		op.getOrgname().sendKeys(name);
		String email = f.readDataFromExcel("OrganizationData", 1, 2);
		op.getEmailtextbox().sendKeys(email);
		WebElement element = op.getIndustrydrop();
		SeleniumUtility s= new SeleniumUtility();
		s.selectOptionFromDrop(element, "Engineering");
		String billaddress = f.readDataFromExcel("OrganizationData", 1, 3);
		String shipaddress = f.readDataFromExcel("OrganizationData", 1, 4);
		String billcity = f.readDataFromExcel("OrganizationData", 1, 5);
		String shipcity = f.readDataFromExcel("OrganizationData", 1, 8);
		String billstate = f.readDataFromExcel("OrganizationData", 1, 7);
		String shipstate = f.readDataFromExcel("OrganizationData", 1, 9);
		Assert.fail();
		String billcountry = f.readDataFromExcel("OrganizationData", 1, 6);
		String shipcountry = f.readDataFromExcel("OrganizationData", 1, 10);
		op.getBilladdress().sendKeys(billaddress);
		op.getShippingAddress().sendKeys(shipaddress);
		op.getBillcity()	.sendKeys(billcity);
		op.getShipCity().sendKeys(shipcity);
		op.getBillState().sendKeys(billstate);
		op.getShipState().sendKeys(shipstate);
		op.getBillCountry().sendKeys(billcountry);
		op.getShipCountry().sendKeys(shipcountry);
		Thread.sleep(5000);
		op.getSaveBtn().click();
		soft.assertAll();
		
	}

}
