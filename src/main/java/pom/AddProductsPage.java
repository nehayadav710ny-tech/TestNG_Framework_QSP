package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddProductsPage {
	 WebDriver driver;

		public AddProductsPage(WebDriver driver) {
			this.driver= driver;
			PageFactory.initElements(driver, this);
		}
	
	@FindBy(name = "productId")
	private WebElement ProductId;
	
	@FindBy(name = "productName")
	private WebElement ProductName;
	
	@FindBy(name = "productCategory")
	private WebElement Productcategory;
	
	@FindBy(name = "quantity")
	private WebElement Quantity;
	
	@FindBy(name= "price")
	private WebElement Price;
	
	@FindBy(xpath="//select[@name='vendorId']")
	private WebElement Vendor;
	
	@FindBy(xpath =  "//button[@type='submit']")
	private WebElement AddBtn;
	
	@FindBy(xpath =  "//select[@name='vendorId']/option[text()='Vendor_54881 - (Electronics)']")
	private WebElement vendorDropDownValue;
	
	
	

	
	public WebElement getProductId() {
		return ProductId;
	}

	public WebElement getProductName() {
		return ProductName;
	}

	public WebElement getProductcategory() {
		return Productcategory;
	}

	public WebElement getQuantity() {
		return Quantity;
	}

	public WebElement getPrice() {
		return Price;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getVendorId() {
		return Vendor;
	}

	public WebElement getAddBtn() {
		return AddBtn;
	}
	
	public WebElement getVendorDropDownValue() {
		return vendorDropDownValue;
	}
	
	
	
	
}
 