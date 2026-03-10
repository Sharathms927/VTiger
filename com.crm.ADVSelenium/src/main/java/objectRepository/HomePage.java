package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement profileelement;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signoutlink;
	
	@FindBy(linkText = "Calendar")
	private WebElement calenderlink;
	
	@FindBy(linkText = "Leads")
	private WebElement leadslink;
	
	@FindBy(linkText = "Organizations")
	private WebElement Organizationslink;
	
	@FindBy(linkText = "Opportunities")
	private WebElement Opportunitieslink;
	
	@FindBy(linkText = "Products")
	private WebElement Productslink;
	
	@FindBy(linkText = "Documents")
	private WebElement Documentslink;
	
	@FindBy(linkText = "Email")
	private WebElement Emaillink;
	
	@FindBy(linkText = "Trouble Tickets")
	private WebElement TroubleTicketslink;
	
	@FindBy(linkText = "Dashboard")
	private WebElement Dashboardlink;
	
	@FindBy(linkText = "More")
	private WebElement Morelink;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getProfileelement() {
		return profileelement;
	}

	public WebElement getSignoutlink() {
		return signoutlink;
	}

	public WebElement getCalenderlink() {
		return calenderlink;
	}

	public WebElement getLeadslink() {
		return leadslink;
	}

	public WebElement getOrganizationslink() {
		return Organizationslink;
	}

	public WebElement getOpportunitieslink() {
		return Opportunitieslink;
	}

	public WebElement getProductslink() {
		return Productslink;
	}

	public WebElement getDocumentslink() {
		return Documentslink;
	}

	public WebElement getEmaillink() {
		return Emaillink;
	}

	public WebElement getTroubleTicketslink() {
		return TroubleTicketslink;
	}

	public WebElement getDashboardlink() {
		return Dashboardlink;
	}

	public WebElement getMorelink() {
		return Morelink;
	}

	
	
	
	

}
