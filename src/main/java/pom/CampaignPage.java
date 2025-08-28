package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage {
	WebDriver driver;

	
	//Constructor 
	public CampaignPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	

	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement Createcampaign;

	@FindBy(xpath = "//a[text()='Campaigns']")
	private WebElement Campaign;
	
	@FindBy(linkText = "Products")
	private WebElement products;
	
	@FindBy(xpath = "//span[text()='Add Product']")
	private WebElement AddProduct;

	public WebElement getCreatecampaign() {
		return Createcampaign;
	}

	public WebElement getAddProduct() {
		return AddProduct;
	}

	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastmsg;

	@FindBy(className = "user-icon")
	private WebElement UserIcon;

	@FindBy(xpath = "//div[text()='Logout ']")
	private WebElement Logout;
	
	@FindBy(linkText = "Leads")
	private WebElement leadButton;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCampaign() {
		return Campaign;
	}

	public WebElement getCreateCampaign() {
		return Createcampaign;
	}

	public WebElement getProducts() {
		return products;
	}

	public WebElement getToastmsg() {
		return toastmsg;
	}

	public WebElement getUserIcon() {
		return UserIcon;
	}

	public WebElement getLogout() {
		return Logout;
	}

	public WebElement getLeadButton() {
		return leadButton;
	}

	
	

	
}
