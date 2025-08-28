package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	 WebDriver driver;

	public WebElement getCampaign() {
		return Campaign;
	}
	public WebElement getProducts() {
		return products;
	}

	public CreateCampaignPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//a[text()='Campaigns']")
	private WebElement Campaign;
	
	@FindBy(linkText = "Products")
	private WebElement products;
	
	
	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement createCampaign;
	
	@FindBy(name="campaignId")
	private WebElement campaignId;
	
	@FindBy(name = ("campaignName"))
	private WebElement campaignName;
	
	@FindBy(name = ("campaignStatus"))
	private WebElement campaignStatus;
	
	@FindBy(name = ("targetSize"))
	private WebElement targetSize;
	
	@FindBy(name = "targetAudience")
	private WebElement targetAudieance;
	
	@FindBy(name="expectedCloseDate")
	private WebElement expectedDD;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement SubmitBtn;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastmsg;
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement closemsg;

	
	public WebElement getClosemsg() {
		return closemsg;
	}

	public void setClosemsg(WebElement closemsg) {
		this.closemsg = closemsg;
	}
	@FindBy(className = "user-icon")
	private WebElement UserIcon;
	
	@FindBy(xpath = "//div[text()='Logout ']")
	private WebElement Logout;
	
	public WebElement getUserIcon() {
		return UserIcon;
	}

	public void setUserIcon(WebElement userIcon) {
		UserIcon = userIcon;
	}
	
	
	public WebElement getLogout() {
		return Logout;
	}

	public void setLogout(WebElement logout) {
		Logout = logout;
	}

	public WebElement getToastmsg() {
		return toastmsg;
	}

	public void setToastmsg(WebElement toastmsg) {
		this.toastmsg = toastmsg;
	}

	public WebElement getSubmitBtn() {
		return SubmitBtn;
	}

	public void setSubmitBtn(WebElement submitBtn) {
		SubmitBtn = submitBtn;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCreateCampaign() {
		return createCampaign;
	}

	public WebElement getCampaignId() {
		return campaignId;
	}

	public WebElement getCampaignName() {
		return campaignName;
	}

	public WebElement getCampaignStatus() {
		return campaignStatus;
	}

	public WebElement getTargetSize() {
		return targetSize;
	}

	public WebElement getTargetAudieance() {
		return targetAudieance;
	}

	public WebElement getExpectedDD() {
		return expectedDD;
	}

	
	

}
