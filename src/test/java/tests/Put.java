package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import utilities.RestAssuredUtilities;

public class Put {
	RestAssuredUtilities utils = new RestAssuredUtilities();
	
	
	String address= "70, Pantaloon City, INDIA";
	@Test(priority=2)
	public void putRequest() throws IOException {
		utils.putRequest(address);
	}

}
