package testNG;

import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestCases {
	
	@BeforeTest
	public void login() {
		System.out.println("Login in to application ");
		Reporter.log("Login in to application");
		
	}
	
	@AfterTest
	public void logOut() {
		System.out.println("Log out from application ");
		Reporter.log("Log out from application");
	}
	
	
	@Test(priority = 1)
	public void verifyHomePage() {
		
		System.out.println(" Home Page is displayed ");
		Reporter.log("Home Page is displayed ");
		
	}
	
	@Test(priority = 0)
	public void verifySearchInputBox() {
		
		System.out.println(" Search input box is displayed ");
		Reporter.log(" Search input box is displayed  ");
		
	}


}
