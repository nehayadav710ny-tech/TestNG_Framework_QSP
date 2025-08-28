package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Facebook_url_ThreadPoolSize {
	
	@Test(invocationCount = 4, threadPoolSize = 2)
	public void facebook() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}

	
}
