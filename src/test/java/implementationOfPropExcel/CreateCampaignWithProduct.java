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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtilities.ExcelUtility;
import genericUtilities.JavaUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import pom.AddProductsPage;
import pom.CampaignPage;
import pom.CreateCampaignPage;
import pom.LoginPage;

public class CreateCampaignWithProduct {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = null;

		PropertiesFileUtility plib = new PropertiesFileUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();
		WebDriverUtility webDriverUtility = new WebDriverUtility();
		// Reading data from properties file
		String BROWSER = plib.togetdataFromPropertiesFile("browser");
		String URL = plib.togetdataFromPropertiesFile("url");
		String USERNAME = plib.togetdataFromPropertiesFile("username");
		String PASSWORD = plib.togetdataFromPropertiesFile("password");

		// Reading data from excel

		String PRODUCT_NAME = elib.toReadDataFromExcelFile("CreateProduct", 1, 0);
		String DROPDOWN1 = elib.toReadDataFromExcelFile("CreateProduct", 1, 1);
		String QUANTITY = elib.toReadDataFromExcelFile("CreateProduct", 1, 2);
		String PRICE = elib.toReadDataFromExcelFile("CreateProduct", 1, 3);
		String DROPDOWN2 = elib.toReadDataFromExcelFile("CreateProduct", 1, 4);
		System.out.println("Dropdown 2--^%^&$^%%#&#----->>" + DROPDOWN2);

		// POM Classes Objects -->>
		AddProductsPage addProduct = new AddProductsPage(driver);
		LoginPage loginPage = new LoginPage(driver);
		CampaignPage campaignPage = new CampaignPage(driver);

		// -------------------------------------->>>

		if (BROWSER.equals("edge")) {
			System.setProperty("webdriver.edge.driver", "./src/main/resources/driver/msedgedriver.exe");
			driver = new EdgeDriver();
		} else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		webDriverUtility.waitforPageToLoad(driver);
		driver.get(URL);

		// Using to zoom out the browser to view the create campaign Button
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom='80%'");

		// login action

		loginPage.getUN().sendKeys(USERNAME);
		loginPage.getPWD().sendKeys(PASSWORD);
		loginPage.getLoginbtn().click();

		// Add product button click

		campaignPage.getProducts().click();
		campaignPage.getAddProduct().click();

		// Add product

		addProduct.getProductName().sendKeys(PRODUCT_NAME + jlib.getRandomNumber());
		addProduct.getProductcategory().sendKeys(DROPDOWN1);
		addProduct.getQuantity().clear();
		addProduct.getQuantity().sendKeys(QUANTITY);
		addProduct.getPrice().clear();
		addProduct.getPrice().sendKeys(PRICE);

		webDriverUtility.waitForVisibilityOfElement(driver, addProduct.getVendorDropDownValue());
		addProduct.getVendorId().sendKeys(DROPDOWN2);
		addProduct.getAddBtn().click();

		WebElement toastmsg = campaignPage.getToastmsg();
		webDriverUtility.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();

		if (msg.contains(PRODUCT_NAME)) {

			System.out.println("campaign created");
		} else {
			System.out.println("campaign not created");
		}
		WebElement userIcon = campaignPage.getUserIcon();
		webDriverUtility.clickOnWebelement(driver, userIcon);
		campaignPage.getLogout().click();
		driver.quit();
	}
}
