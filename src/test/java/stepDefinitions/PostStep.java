package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.en.*;
import utilities.RestAssuredUtilities;
import utilities.ValidationUtilities;

public class PostStep {
	
	RestAssuredUtilities util = new RestAssuredUtilities();
	ValidationUtilities valUtil = new ValidationUtilities();
	
	@Given("Enter the baseuri and postrequest endpoint")
	public void enter_the_baseuri_and_postrequest_endpoint() throws IOException {
		
		util.postRequest();
		
	   }

	@When("validate the response")
	public void validate_the_response() throws IOException {
		valUtil.statuscodeValidation();
	    
	}

	@Then("log the results")
	public void log_the_results() {
	    System.out.println("Logging results");
	}

}
