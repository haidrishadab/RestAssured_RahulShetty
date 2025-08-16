package utilities;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.io.PrintStream;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import payloads.RequestBody;
import utilities.LoadConfig;
import utilities.Resource;

public class RestAssuredUtilities {
	
	PrintStream log;
	
		public void postRequest() throws IOException {
			
		log=new PrintStream(".\\src\\test\\resources\\Logger\\postLog.txt");
		
		RequestBody postBody = new RequestBody();
		
		Response res = given()
				.spec(BaseTest.setup())
				.filter(RequestLoggingFilter.logRequestTo(log))
				.filter(ResponseLoggingFilter.logResponseTo(log))
		.queryParam("key", "qaclick123")
			.header("Content-Type","application/json")
			.body(postBody.postBody())
			.log().all()
		.when()
			.post(Resource.postResource.getResource())
		.then()
			.statusCode(200)
			.log().all()
			.extract().response();	
		
		String place_id = res.jsonPath().getString("place_id");
		LoadConfig.storeConfig("place_id", place_id);
	}
	
	public void getRequest() throws IOException {
		
		log=new PrintStream(".\\src\\test\\resources\\Logger\\getLog.txt");
		
		Response res = given()
				.spec(BaseTest.setup())
				.filter(RequestLoggingFilter.logRequestTo(log))
				.filter(ResponseLoggingFilter.logResponseTo(log))
			.queryParam("key","qaclick123")
			.queryParam("place_id",LoadConfig.loadConfig().getProperty("place_id"))
			.log().all()
		.when()
			.get(Resource.getResource.getResource())
		.then()
			.statusCode(200)
			.log().all()
			.extract().response();
	}
		
		public void putRequest(String address) throws IOException {
			
			log=new PrintStream(".\\src\\test\\resources\\Logger\\putLog.txt");
			
			RequestBody putBody = new RequestBody();

			Response res = given().spec(BaseTest.setup())
				.filter(RequestLoggingFilter.logRequestTo(log))
				.filter(ResponseLoggingFilter.logResponseTo(log))
				.queryParam("key", "qaclick123")
				.queryParam("place_id", LoadConfig.loadConfig().getProperty("place_id"))
				.body(putBody.updateBody(address))
				.log().all()
			.when()
				.put(Resource.putResource.getResource())
			.then()
				.statusCode(200)
				.log().all()
				.extract().response();
		}
		
		
		public void deleteRequest() throws IOException {
			
			log=new PrintStream(".\\src\\test\\resources\\Logger\\deleteLog.txt");
			
			
			RequestBody delBody = new RequestBody();
			
			Response res = given().spec(BaseTest.setup())
				.filter(RequestLoggingFilter.logRequestTo(log))
				.filter(ResponseLoggingFilter.logResponseTo(log))
				.queryParam("key", "qaclick123")
				.header("Content-Type","application/json")
				.body(delBody.deleteBody())
				.log().all()
			.when()
				.delete(Resource.deleteResource.getResource())
			.then()
				.statusCode(200)
				.log().body()
				.extract().response();
		}


}
