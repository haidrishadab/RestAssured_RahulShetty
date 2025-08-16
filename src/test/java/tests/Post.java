package tests;

import java.io.IOException;
import org.testng.annotations.*;

import utilities.RestAssuredUtilities;

	public class Post {
	RestAssuredUtilities utils = new RestAssuredUtilities();
	
	@Test(priority=1)
	public void postRequest() throws IOException {
		utils.postRequest();
	}

}
