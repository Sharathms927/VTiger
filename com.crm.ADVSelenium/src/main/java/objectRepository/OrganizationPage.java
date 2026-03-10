package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	@FindBy(xpath = "//img[@title='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(name = "accountname")
	private WebElement orgname;
	
	@FindBy(id = "email1")
	private WebElement emailtextbox;
	
	@FindBy(name="industry")
	private WebElement industrydrop;
	
	@FindBy(name="bill_street")
	private WebElement billaddress;
	
	@FindBy(name="ship_street")
	private WebElement shippingAddress;
	
	@FindBy(name="bill_city")
	private WebElement billcity;
	
	@FindBy(name="bill_state")
	private WebElement billState;
	
	@FindBy(name="bill_country")
	private WebElement billCountry;
	
	@FindBy(name="ship_city")
	private WebElement ShipCity;
	
	@FindBy(name="ship_state")
	private WebElement ShipState;
	
	@FindBy(name="ship_country")
	private WebElement ShipCountry;
	
	@FindBy(name="description")
	private WebElement Description;
	
	@FindBy(name="button")
	private WebElement SaveBtn;
	
	@FindBy(xpath="//input[@value='  Cancel  ']")
	private WebElement CancelBtn;
	
	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getPlusicon() {
		return plusicon;
	}

	public WebElement getOrgname() {
		return orgname;
	}

	
	public WebElement getEmailtextbox() {
		return emailtextbox;
	}


	public WebElement getIndustrydrop() {
		return industrydrop;
	}

	public WebElement getBilladdress() {
		return billaddress;
	}

	public WebElement getShippingAddress() {
		return shippingAddress;
	}

	public WebElement getBillcity() {
		return billcity;
	}

	public WebElement getBillState() {
		return billState;
	}

	public WebElement getBillCountry() {
		return billCountry;
	}

	public WebElement getShipCity() {
		return ShipCity;
	}

	public WebElement getShipState() {
		return ShipState;
	}

	public WebElement getShipCountry() {
		return ShipCountry;
	}

	public WebElement getDescription() {
		return Description;
	}

	public WebElement getSaveBtn() {
		return SaveBtn;
	}

	public WebElement getCancelBtn() {
		return CancelBtn;
	}

	
}
