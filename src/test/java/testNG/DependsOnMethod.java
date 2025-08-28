package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethod {
	@Test
	public void createAccount() {
		Reporter.log("create account", true);
	}
	@Test(dependsOnMethods = "createAccount")
	public void updateAccount() {
		Reporter.log("update account", true);
	}
	@Test(dependsOnMethods = {"createAccount", "updateAccount"})
	public void deleteAccount() {
		Reporter.log("delete account", true);
	}

}
