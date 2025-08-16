Feature: To validate the rahul shetty endpoints with the given request


Scenario: To validate the post request
	Given Enter the baseuri and postrequest endpoint
	When validate the response
	And log the results 

Scenario: to validate the get request
	Given Post request should be called 
	When Enter the baseuri and get request
	Then Validatee the response
	And logg the results


Scenario: to validate the put request
	Given  Post request should called earlier 
	When Enter the baseuri and put request
	Then Validate  response
	And log  results

Scenario: to validate the delete request
	Given  Post request called 
	When Enter the baseuri and delete request
	Then Validated  response
	And logging the results

