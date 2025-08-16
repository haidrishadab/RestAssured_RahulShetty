package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import utilities.RestAssuredUtilities;

public class Get {
	RestAssuredUtilities utils = new RestAssuredUtilities();
	
	@Test(priority=3 )
	public void getRequest() throws IOException {
		utils.getRequest();
	}

}
