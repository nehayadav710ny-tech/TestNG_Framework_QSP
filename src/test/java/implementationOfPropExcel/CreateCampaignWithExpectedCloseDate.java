package implementationOfPropExcel;


import java.io.FileInputStream;
import java.io.IOException;
import java.text.ParseException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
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

public class CreateCampaignWithExpectedCloseDate {

	public static void main(String[] args) throws IOException, InterruptedException, ParseException {

		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
		FileInputStream fis1 = new FileInputStream("./src/test/resources/E22.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet Sh = wb.getSheet("CreateCampaign");

		String CAMPAIGN_NAME = Sh.getRow(1).getCell(2).getStringCellValue();
		String TARGET_SIZE = Sh.getRow(1).getCell(3).getStringCellValue();
		String STATUS = Sh.getRow(1).getCell(4).getStringCellValue();
		String EXPECTED_CLOSE_DATE = Sh.getRow(1).getCell(5).getStringCellValue();
		
		System.out.println("Expected Date From Excel---->>>"+EXPECTED_CLOSE_DATE);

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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);

		// Using to zoom out the browser to view the create campaign Button
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom='80%'");

		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		
		//Campaign Name
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGN_NAME);
		
		//Target Size
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys(TARGET_SIZE);
		//Status
		driver.findElement(By.name("campaignStatus")).sendKeys(STATUS);

		
		// Code to Enter Expected close Date
		
//		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
//		Date parsedDate = sim.parse(EXPECTED_CLOSE_DATE);
//		String reqdate = sim.format(parsedDate);
//
//		System.out.println("Final Expected Close Date -->> " + reqdate);

		// Enter into the field
		driver.findElement(By.name("expectedCloseDate")).clear();
		driver.findElement(By.name("expectedCloseDate")).sendKeys(EXPECTED_CLOSE_DATE);
		
		
		Thread.sleep(5000);
		// Click on Create Campaign button
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));

		String msg = toastmsg.getText();

		if (msg.contains(CAMPAIGN_NAME)) {

			System.out.println("campaign created");
		} else {
			System.out.println("campaign not created");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act = new Actions(driver);
		act.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.quit();

	}
}
