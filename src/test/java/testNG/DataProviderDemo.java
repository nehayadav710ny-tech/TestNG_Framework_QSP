package testNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
	
	@Test(dataProvider = "logindetails")
	public void login(String username, String password) {
		System.out.println(username+ "==" + password);
	}
	
	
	@DataProvider
	public Object[][] logindetails(){
		Object[][]objectArray= new Object[3][2];
		objectArray[0][0]="neha";
		objectArray[0][1]= "n123";
		objectArray[1][0]= "ritesh";
		objectArray[1][1]= "r124";
		objectArray[2][0]="sandeep";
		objectArray[2][1]="s123";
		return objectArray;
	}

}
