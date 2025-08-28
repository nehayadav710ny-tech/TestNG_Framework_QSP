package Hardcoding;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateCampaignWithContacts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
//		driver.findElement(http://By.id("username")).sendKeys("rmgyantra");
//		driver.findElement(http://By.id("inputPassword")).sendKeys("rmgy@9999");
//		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
//		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
//		driver.findElement(http://By.name("campaignName")).sendKeys("fb"));
//		WebElement size = driver.findElement(http://By.name("targetSize"));
//		size.clear();
//		size.sendKeys("1");
//		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
//		Thread.sleep(5000);
//		driver.findElement(By.linkText("Contacts")).click();
//		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
//		driver.findElement(http://By.name("organizationName")).sendKeys("org");
//		driver.findElement(http://By.name("title")).sendKeys("org");
//		driver.findElement(http://By.name("contactName")).sendKeys("Amruta");
//		driver.findElement(http://By.name("mobile")).sendKeys("2222222222");
//		driver.findElement(By.xpath("//*[name()='svg' and @data-icon='plus']")).click();
//		String parent = driver.getWindowHandle();
//		Set<String> child = driver.getWindowHandles();
//		child.remove(parent);
//		for (String ele : child) {
//			driver.switchTo().window(ele);
//			WebElement dropdown3 = driver.findElement(http://By.id("search-criteria"));
//			Select sel2 = new Select(dropdown3);
//			sel2.selectByVisibleText("Campaign Name");
//			driver.findElement(http://By.id("search-input")).sendKeys("fb");
//			driver.findElement(By.xpath("//button[text()='Select']")).click();
//		}
//		driver.switchTo().window(parent);
//	
//		driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
//
//		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOf(toastmsg));
//		String msg = toastmsg.getText();
//		System.out.println(msg);
//		if (msg.contains("2222222222")) {
//			System.out.println("contact are created");
//		} else {
//			System.out.println("contact not created");
//		}
//		Thread.sleep(5000);
//		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
//		Actions act = new Actions(driver);
//		act.moveToElement(icon).click().perform();
//		WebElement logout = driver.findElement(By.xpath("//div[text()='Logout ']"));
//		act.moveToElement(logout).click().perform();
	}

}
