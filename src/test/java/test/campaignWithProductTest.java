package test;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Configuration.BaseClass;
import genericUtilities.ExcelUtility;
import genericUtilities.JavaUtility;
import genericUtilities.WebDriverUtility;
import pom.AddProductsPage;
import pom.CampaignPage;

public class campaignWithProductTest extends BaseClass {

	// Utilities
	ExcelUtility excelUtility = new ExcelUtility();
	WebDriverUtility waitUtility = new WebDriverUtility();
	JavaUtility javaUtility = new JavaUtility();

	String PRODUCT_NAME = null;
	String DROPDOWN1 = null;
	String QUANTITY = null;
	String PRICE = null;
	String DROPDOWN2 = null;

	@Test(groups = "regression")
	public void createCampaignWithProductTest() throws EncryptedDocumentException, IOException, InterruptedException {

		PRODUCT_NAME = excelUtility.toReadDataFromExcelFile("CreateProduct", 1, 0);
		DROPDOWN1 = excelUtility.toReadDataFromExcelFile("CreateProduct", 1, 1);
		QUANTITY = excelUtility.toReadDataFromExcelFile("CreateProduct", 1, 2);
		PRICE = excelUtility.toReadDataFromExcelFile("CreateProduct", 1, 3);
		DROPDOWN2 = excelUtility.toReadDataFromExcelFile("CreateProduct", 1, 4);

		CampaignPage campaignPage = new CampaignPage(driver);
		AddProductsPage addProduct = new AddProductsPage(driver);
		// Add product button click

		campaignPage.getProducts().click();
		campaignPage.getAddProduct().click();
		
		int random = javaUtility.getRandomNumber();
		String productName = PRODUCT_NAME + random;
		
		System.out.println("Product Name -->>"+productName);

		// Add product

		addProduct.getProductName().sendKeys(productName);
		addProduct.getProductcategory().sendKeys(DROPDOWN1);
		addProduct.getQuantity().clear();
		addProduct.getQuantity().sendKeys(QUANTITY);
		addProduct.getPrice().clear();
		addProduct.getPrice().sendKeys(PRICE);

		waitUtility.waitForVisibilityOfElement(driver, addProduct.getVendorDropDownValue());
		Thread.sleep(10000);
		addProduct.getVendorId().sendKeys(DROPDOWN2);
		addProduct.getAddBtn().click();

		WebElement toastmsg = campaignPage.getToastmsg();
		waitUtility.waitForVisibilityOfElement(driver, toastmsg);
		String Actualmsg = toastmsg.getText();
		
		System.out.println("Toster Actual Message from UI  -->>"+Actualmsg);
		String expMessage ="Product " + productName + " Successfully Added";
		System.out.println("Expected message  -->>"+expMessage);
		
		Assert.assertEquals(Actualmsg,expMessage);

	}
}
