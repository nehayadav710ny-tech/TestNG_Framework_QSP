package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample {
	@Test(priority = 0)
public void purchaseproduct() {
	Reporter.log("purchase product executed", true);
}
	@Test(priority = 1)
public void updateproduct() {
	Reporter.log("update product executed", true);
}
@Test(priority = 2)
public void deleteproduct() {
	Reporter.log("delete product executed", true);
}
}
