package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//declaration
	@FindBy(name = "user_name")
	private WebElement untx;
	
	@FindBy(name = "user_password")
	private WebElement pwtx;

	@FindBy(id = "submitButton")
	private WebElement lgtx;
	
	//Initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUntx() {
		return untx;
	}

	public WebElement getPwtx() {
		return pwtx;
	}

	public WebElement getLgtx() {
		return lgtx;
	}

}
