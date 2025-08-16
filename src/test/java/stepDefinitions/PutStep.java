package stepDefinitions;
import java.io.IOException;

import io.cucumber.java.en.*;
import utilities.RestAssuredUtilities;
import utilities.ValidationUtilities;
public class PutStep {

	RestAssuredUtilities util = new RestAssuredUtilities();
	ValidationUtilities valUtil = new ValidationUtilities();
	
	@Given("Post request should called earlier")
	public void post_request_should_called_earlier() {
	    System.out.println("Post Called Earlier");
	}
	
	@When("Enter the baseuri and put request")
	public void enter_the_baseuri_and_put_request() throws IOException {
//		String address= "70, Pantaloon City, INDIA";
	    util.putRequest("70, Pantaloon City, INDIA");
	}

	@Then("Validate  response")
	public void validate_response() throws IOException {
	    valUtil.statuscodeValidation();;
	}

	@Then("log  results")
	public void log_results() {
	    System.out.println("Logging Result");
	}

}
