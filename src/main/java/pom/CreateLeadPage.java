package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateLeadPage {
	WebDriver driver;
	
	//constructor
	public CreateLeadPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[@class='btn btn-info']")
	private WebElement createLeadButton;
	
	@FindBy(className = "name")
	private WebElement leadname;
	
	@FindBy(className = "leadSource")
	private WebElement leadSource;
	
	@FindBy(className = "industry")
	private WebElement industry;
	
	@FindBy(className = "phone")
	private WebElement phoneNo;

	@FindBy(className = "email")
	private WebElement email;
}