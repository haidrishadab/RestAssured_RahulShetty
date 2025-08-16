package stepDefinitions;
import java.io.IOException;

import io.cucumber.java.en.*;
import utilities.RestAssuredUtilities;
import utilities.ValidationUtilities;
public class DeleteStep {
	
	RestAssuredUtilities util = new RestAssuredUtilities();
	ValidationUtilities valUtil = new ValidationUtilities();
	
	@Given("Post request called")
	public void post_request_called() {
	    System.out.println("Post Called Earlier");
	}
	
	@When("Enter the baseuri and delete request")
	public void enter_the_baseuri_and_delete_request() throws IOException {
	    util.deleteRequest();
	}
	
	@Then("Validated  response")
	public void validated_response() throws IOException {
	    valUtil.statuscodeValidation();;
	}

	@Then("logging the results")
	public void logging_the_results() {
	    System.out.println("Logging results");
	}

	

}
