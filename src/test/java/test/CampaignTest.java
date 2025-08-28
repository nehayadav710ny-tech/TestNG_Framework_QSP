package test;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Configuration.BaseClass;
import genericUtilities.ExcelUtility;
import genericUtilities.JavaUtility;
import genericUtilities.WebDriverUtility;
import pom.CampaignPage;
import pom.CreateCampaignPage;

@Listeners(listener.ListenerImplementation.class)
public class CampaignTest extends BaseClass {

	// Utilities
	ExcelUtility excelUtility = new ExcelUtility();
	WebDriverUtility waitUtility = new WebDriverUtility();
	JavaUtility javaUtility = new JavaUtility();

	// Reading data from excel
	String CAMPAIGN_NAME = null;
	String TARGET_SIZE = null;
	String STATUS = null;
	String PRODUCT_NAME = null;
	String DROPDOWN1 = null;
	String QUANTITY = null;
	String PRICE = null;
	String DROPDOWN2 = null;


	@Test(groups = "smoke")
	public void createCampaignTest() throws EncryptedDocumentException, IOException {

		CampaignPage campaignPage = new CampaignPage(driver);
		CreateCampaignPage createCampaignPage = new CreateCampaignPage(driver);

		CAMPAIGN_NAME = excelUtility.toReadDataFromExcelFile("Createcampaign", 1, 2);
		TARGET_SIZE = excelUtility.toReadDataFromExcelFile("Createcampaign", 1, 3);
	
		//Create Unique Campaign Name
		int randomNo = javaUtility.getRandomNumber();
		String CampaignName = CAMPAIGN_NAME + randomNo;
		
		System.out.println("camp -->>"+CampaignName);

		// click on create campaign button
		campaignPage.getCreateCampaign().click();

		// enter details
		createCampaignPage.getCampaignName().sendKeys(CampaignName);
		createCampaignPage.getTargetSize().clear();
		createCampaignPage.getTargetSize().sendKeys(TARGET_SIZE);
		createCampaignPage.getSubmitBtn().click();

		// validation
		WebElement toastmsg = createCampaignPage.getToastmsg();
		waitUtility.waitForVisibilityOfElement(driver, toastmsg);
		String ActualMsg = toastmsg.getText();
		
		System.out.println("Toster Actual Message from UI  -->>"+ActualMsg);
		
		String expMessage ="Campaign " + CAMPAIGN_NAME + " Successfully Added";
		
		System.out.println("Expected message  -->>"+expMessage);

		
		Assert.assertEquals(ActualMsg, expMessage );
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();

	}

	@Test(groups = "regression" ,enabled = true )
	public void createCampaignWithExpectedCloseDateTest() throws EncryptedDocumentException, IOException {
		CampaignPage campaignPage = new CampaignPage(driver);
		CreateCampaignPage createCampaignPage = new CreateCampaignPage(driver);

		CAMPAIGN_NAME = excelUtility.toReadDataFromExcelFile("Createcampaign", 1, 2);
		TARGET_SIZE = excelUtility.toReadDataFromExcelFile("Createcampaign", 1, 3);

		int randomNo = javaUtility.getRandomNumber();
		String CampaignName = CAMPAIGN_NAME + randomNo;

		// click on create campaign button
		campaignPage.getCreateCampaign().click();

		// enter details
		createCampaignPage.getCampaignName().sendKeys(CampaignName);
		createCampaignPage.getTargetSize().clear();
		createCampaignPage.getTargetSize().sendKeys(TARGET_SIZE);

		// enter expected date
		waitUtility.passInput(driver, createCampaignPage.getExpectedDD(), javaUtility.togetRequiredDate(30));
		createCampaignPage.getSubmitBtn().click();

		// validation
		WebElement toastmsg = createCampaignPage.getToastmsg();

		waitUtility.waitForVisibilityOfElement(driver, toastmsg);

		String Actualmsg = toastmsg.getText();
		
		System.out.println("Toster Actual Message from UI  -->>"+Actualmsg);
		String expMessage ="Campaign " + CAMPAIGN_NAME + " Successfully Added";
		System.out.println("Expected message  -->>"+expMessage);
		
		Assert.assertEquals(Actualmsg, expMessage);
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();

	}

	@Test(groups = "smoke", enabled = true)
	public void createCampaignWithStatusTest() throws EncryptedDocumentException, IOException {
		CampaignPage campaignPage = new CampaignPage(driver);
		CreateCampaignPage createCampaignPage = new CreateCampaignPage(driver);

		CAMPAIGN_NAME = excelUtility.toReadDataFromExcelFile("Createcampaign", 1, 2);
		TARGET_SIZE = excelUtility.toReadDataFromExcelFile("Createcampaign", 1, 3);
		STATUS = excelUtility.toReadDataFromExcelFile("Createcampaign", 1, 4);

		// click on create campaign button
		campaignPage.getCreateCampaign().click();

		int randomNo = javaUtility.getRandomNumber();
		String CampaignName = CAMPAIGN_NAME + randomNo;

		// enter details
		createCampaignPage.getCampaignName().sendKeys(CampaignName);
		createCampaignPage.getTargetSize().clear();
		createCampaignPage.getTargetSize().sendKeys(TARGET_SIZE);
		createCampaignPage.getCampaignStatus().sendKeys(STATUS);
		createCampaignPage.getSubmitBtn().click();

		// validation
		WebElement toastmsg = createCampaignPage.getToastmsg();
		waitUtility.waitForVisibilityOfElement(driver, toastmsg);
		String Actualmsg = toastmsg.getText();
		
		System.out.println("Toster Actual Message from UI  -->>"+Actualmsg);
		String expMessage ="Campaign " + CAMPAIGN_NAME + " Successfully Added";
		System.out.println("Expected message  -->>"+expMessage);
		
		Assert.assertEquals(Actualmsg, expMessage );
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
	}

}
