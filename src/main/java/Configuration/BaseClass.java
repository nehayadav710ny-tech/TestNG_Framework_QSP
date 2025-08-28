package Configuration;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import pom.CampaignPage;
import pom.LoginPage;

public class BaseClass {

	//Non static driver (Object level)
	public WebDriver driver = null;
	//static driver (Class level)
	public static WebDriver sdriver = null;

	PropertiesFileUtility properties = new PropertiesFileUtility();
	WebDriverUtility wait = new WebDriverUtility();

	@BeforeSuite(groups = { "smoke", "regression" })
	public void beforeSuite() {
		System.out.println("before suite ");
	}

	@BeforeTest(groups = { "smoke", "regression" })
	public void beforeTest() {
		System.out.println("before Test ");
	}

	
	//@Parameters("BROWSER") //Picking Browser from XML file
	@BeforeClass(groups = { "smoke", "regression" })
	public void beforeClass() throws IOException {
		System.out.println("before Class ");
		
		//Picking browser from Properties file
		 String BROWSER = properties.togetdataFromPropertiesFile("browser");
		//String BROWSER=browser;
		if (BROWSER.equals("edge")) {
			System.setProperty("webdriver.edge.driver", "./src/main/resources/driver/msedgedriver.exe");
			driver = new EdgeDriver();
			
		} else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
			
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}

		sdriver = driver; 
		driver.manage().window().maximize();
	}

	@BeforeMethod(groups = { "smoke", "regression" })
	public void beforeMethod() throws IOException {
		System.out.println("before Method ");
		String URL = properties.togetdataFromPropertiesFile("url");
		String USERNAME = properties.togetdataFromPropertiesFile("username");
		String PASSWORD = properties.togetdataFromPropertiesFile("password");
		driver.get(URL);

		// Using to zoom out the browser to view the create campaign Button
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom='80%'");
		wait.waitforPageToLoad(driver);

		LoginPage login = new LoginPage(driver);

		login.getUN().sendKeys(USERNAME);
		login.getPWD().sendKeys(PASSWORD);
		login.getLoginbtn().click();
	}

	@AfterMethod(groups = { "smoke", "regression" })
	public void AfterMethod() {
		System.out.println("After Method ");
		CampaignPage campainPage = new CampaignPage(driver);
		WebElement icon = campainPage.getUserIcon();
		wait.clickOnWebelement(driver, icon);
		icon.click();
		campainPage.getLogout().click();
	}

	@AfterClass(groups = { "smoke", "regression" })
	public void AfterClass() {
		driver.quit();
		System.out.println("Terminating Browser");

	}

	@AfterTest(groups = { "smoke", "regression" })
	public void AfterTest() {

	}

	@AfterSuite(groups = { "smoke", "regression" })
	public void AfterSuite() {


	}
	

}
