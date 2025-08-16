package stepDefinitions;
import java.io.IOException;

import io.cucumber.java.en.*;
import utilities.RestAssuredUtilities;
import utilities.ValidationUtilities;

public class GetStep {
	
	RestAssuredUtilities util = new RestAssuredUtilities();
	ValidationUtilities valUtil = new ValidationUtilities();
	
	@Given("Post request should be called")
	public void post_request_should_be_called() {
	    System.out.println("Post Called Earlier");
	}

	@When("Enter the baseuri and get request")
	public void enter_the_baseuri_and_get_request() throws IOException {
		util.getRequest();
	    
	}

	@Then("Validatee the response")
	public void validatee_the_response() throws IOException {
	    valUtil.statuscodeValidation();
	}
	
	@Then("logg the results")
	public void logg_the_results() {
	    System.out.println("Logging results");
	}

}
