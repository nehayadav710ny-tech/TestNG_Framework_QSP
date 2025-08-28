package implementationOfPropExcel;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtilities.ExcelUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import pom.CampaignPage;
import pom.CreateCampaignPage;
import pom.LoginPage;

public class CreateCampaignWithStatus {

	public static void main(String[] args) throws IOException {

		PropertiesFileUtility plib = new PropertiesFileUtility();
		ExcelUtility elib = new ExcelUtility();
		WebDriverUtility wlib= new WebDriverUtility();
		
		// Reading data from properties file
		String BROWSER = plib.togetdataFromPropertiesFile("browser");
		String URL = plib.togetdataFromPropertiesFile("url");
		String USERNAME = plib.togetdataFromPropertiesFile("username");
		String PASSWORD = plib.togetdataFromPropertiesFile("password");

		// Reading data from excel

		String CAMPAIGN_NAME = elib.toReadDataFromExcelFile("Createcampaign", 1, 2);
		String TARGET_SIZE = elib.toReadDataFromExcelFile("Createcampaign", 1, 3);
		String STATUS = elib.toReadDataFromExcelFile("Createcampaign", 1, 4);

		WebDriver driver = null;

		if (BROWSER.equals("edge")) {
			System.setProperty("webdriver.edge.driver", "./src/main/resources/driver/msedgedriver.exe");
			driver = new EdgeDriver();
		} else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		wlib.waitforPageToLoad(driver);
		driver.get(URL);

		// Using to zoom out the browser to view the create campaign Button
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom='80%'");

		//login action
		LoginPage login= new LoginPage(driver);
		login.getUN().sendKeys(USERNAME);
		login.getPWD().sendKeys(PASSWORD);
		login.getLoginbtn().click();
		
		//click on create campaign button
		CampaignPage cmp= new CampaignPage(driver);
		cmp.getCreateCampaign().click();
		
		//enter details
		CreateCampaignPage cp = new CreateCampaignPage(driver);
		cp.getCampaignName().sendKeys(CAMPAIGN_NAME);
		cp.getTargetSize().clear();
		cp.getTargetSize().sendKeys(TARGET_SIZE);
		cp.getCampaignStatus().sendKeys(STATUS);
		cp.getSubmitBtn().click();
		
		//validation
		WebElement toastmsg =cp.getToastmsg();
		wlib.waitForVisibilityOfElement(driver,toastmsg );
		String msg = toastmsg.getText();

		if (msg.contains(CAMPAIGN_NAME)) {
;
			System.out.println("campaign created");
		} else {
			System.out.println("campaign not created");
		}
		WebElement icon = cp.getUserIcon();
		wlib.clickOnWebelement(driver, icon);
		cp.getLogout().click();
		driver.quit();

	}

}