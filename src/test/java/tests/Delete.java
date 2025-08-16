package tests;

import java.io.IOException;
import org.testng.annotations.*;

import utilities.RestAssuredUtilities;

public class Delete {
	RestAssuredUtilities utils = new RestAssuredUtilities();
	
	@Test(priority=4)
	public void deleteRequest() throws IOException {
		utils.deleteRequest();
		
	}

}
