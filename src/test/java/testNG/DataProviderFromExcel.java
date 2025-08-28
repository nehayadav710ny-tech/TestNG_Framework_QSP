package testNG;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderFromExcel {
	
	@Test(dataProvider = "logindetails")
	public void login(String username, String password) throws InterruptedException {
		System.setProperty("webdriver.edge.driver", "./src/main/resources/driver/msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		//WebDriver driver= new ChromeDriver();
		driver.get("http://49.249.28.218:8098/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//login to ninja crm
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		Thread.sleep(2000);
		driver.quit();
	}
	
	
	@DataProvider
	public Object[][] logindetails() throws EncryptedDocumentException, IOException{
	FileInputStream fis = new FileInputStream("C:\\Users\\rahul\\OneDrive\\Desktop\\dataProvider.xlsx");
	Workbook wb =  WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet1");
	int rowcount = sh.getLastRowNum();

	
	
	Object[][] objectArray=new Object[rowcount][2];
	for(int i=0;i<rowcount;i++) {
		objectArray[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
		objectArray[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
	}
		return objectArray;
	}

}
