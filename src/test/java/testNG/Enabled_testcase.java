package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled_testcase {
	@Test(enabled = false)
	public void demo1() {
		Reporter.log("demo1 done", true);
	}
	@Test
	public void demo2() {
		Reporter.log("demo2 done", true);
	}
	@Test(enabled = true)
	public void demo3() {
		Reporter.log("demo3 done", true);
	}

}
