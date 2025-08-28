package genericUtilities;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	public void waitforPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public void waitForVisibilityOfElement(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void switchToFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}

	public void switchToFrame(WebDriver driver, String nameorid) {
		driver.switchTo().frame(nameorid);
	}

	public void switchToFrame(WebDriver driver, WebElement Framelement) {
		driver.switchTo().frame(Framelement);
	}

	public void select(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}

	public void select(WebElement element, String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}

	public void select(String text, WebElement element) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
		;
	}

	public void SwitchToAlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}

	public void SwitchToAlertAndDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}

	public String SwitchToAlertAndGetText(WebDriver driver) {
		String text = driver.switchTo().alert().getText();
		return text;
	}

	public void SwitchToAlertAndSendKeys(WebDriver driver, String text) {
		driver.switchTo().alert().sendKeys(text);
	}

	public void mouseHoverOnWebelement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).click().perform();
	}

	public void clickOnWebelement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).click().perform();
	}

	public void switchToWindow(WebDriver driver) {
		String parent = driver.getWindowHandle();
		Set<String> allwindowId = driver.getWindowHandles();
		allwindowId.remove(parent);
		for (String id : allwindowId) {
			driver.switchTo().window(id);
		}
	}

	// Right-click (context click) on a web element.
	public void rightClick(WebDriver driver, WebElement element) {
		Actions actions = new Actions(driver);
		actions.contextClick(element).perform();
	}
	 //Double-clicks on a web element.
	public void doubleClick(WebDriver driver, WebElement element) {
		Actions actions = new Actions(driver);
		actions.doubleClick(element).perform();
	}
	 //Takes a screenshot and saves it to the given path.
	 
	public void takeScreenshot(WebDriver driver) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File screenshot = ts.getScreenshotAs(OutputType.FILE);
		File destFile = new File("./NinjaCRMpractice/screenshots");
		try {
			FileHandler.copy(screenshot, destFile);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	//Scrolls the page by given x and y pixels.
	 
	public void scrollBy(WebDriver driver, int x, int y) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy("+x+","+y+")");
	}
	//Sends text to an input field after clearing it.

	public void sendText(WebElement element, String text) {
		element.clear();
		element.sendKeys(text);
	}
	
	//pass input
	public void passInput(WebDriver driver, WebElement element, String text) {
	Actions actions = new Actions(driver);
	actions.click(element).sendKeys(text).perform();
}
	public void toScreenshot1(WebDriver driver, String filename) throws IOException {
		TakesScreenshot ts= (TakesScreenshot)driver;
		File temp= ts.getScreenshotAs(OutputType.FILE);
		File perm= new File("./errorshot/"+ filename+".png");
		FileHandler.copy(temp, perm);
	}
}
