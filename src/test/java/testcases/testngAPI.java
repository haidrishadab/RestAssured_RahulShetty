package testcases;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.io.PrintStream;

import org.testng.annotations.*;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import payloads.RequestBody;
import utilities.LoadConfig;
import utilities.Resource;

public class testngAPI {
	
	@BeforeClass
	public void setup() throws IOException {
		RestAssured.baseURI=LoadConfig.loadConfig().getProperty("BASE_URI");
		PrintStream log = new PrintStream(".\\src\\test\\resources\\Logger\\log.txt");
		RestAssured.filters(
				new RequestLoggingFilter(log),
				new ResponseLoggingFilter(log)
				);
	}
	
	
	
	
	@Test(priority=1)
	public void postRequest() throws IOException {
		
		RestAssured.baseURI=LoadConfig.loadConfig().getProperty("BASE_URI");
		RequestBody postBody = new RequestBody();
		 
		
//		String reqBody="{\r\n"
//				+ " \"location\": {\r\n"
//				+ " \"lat\": -38.383494,\r\n"
//				+ " \"lng\": 33.427362\r\n"
//				+ " },\r\n"
//				+ " \"accuracy\": 50,\r\n"
//				+ " \"name\": \"Frontline house\",\r\n"
//				+ " \"phone_number\": \"(+91) 983 893 3937\",\r\n"
//				+ " \"address\": \"29, side layout, cohen 09\",\r\n"
//				+ " \"types\": [\r\n"
//				+ " \"shoe park\",\r\n"
//				+ " \"shop\"\r\n"
//				+ " ],\r\n"
//				+ " \"website\": \"http://google.com\",\r\n"
//				+ " \"language\": \"French-IN\"\r\n"
//				+ "}";
		
		Response res = given()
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
	
	@Test(priority=2)
	public void getRequest() throws IOException {
		
		RestAssured.baseURI=LoadConfig.loadConfig().getProperty("BASE_URI");
		
		Response res = given()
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
	
	@Test(priority=3)
	public void putRequest() throws IOException {
		
		
		RestAssured.baseURI=LoadConfig.loadConfig().getProperty("BASE_URI");
		
		RequestBody putBody = new RequestBody();
//		String putBody = "{\r\n"
//			    + "\"place_id\":\"" + place_id + "\",\r\n"
//			    + "\"address\":\"70 winter walk, INDIA\",\r\n"
//			    + "\"key\":\"qaclick123\"\r\n"
//			    + "}";
		Response res = given()
			.queryParam("key", "qaclick123")
			.queryParam("place_id", LoadConfig.loadConfig().getProperty("place_id"))
			.body(putBody.updateBody("70 Pantaloon Store, INDIA"))
			.log().all()
		.when()
			.put(Resource.putResource.getResource())
		.then()
			.statusCode(200)
			.log().all()
			.extract().response();
	}
	
	@Test(priority=4)
	public void deleteRequest() throws IOException {
		
		RestAssured.baseURI=LoadConfig.loadConfig().getProperty("BASE_URI");
		
		RequestBody delBody = new RequestBody();
//		
//		String delBody = "{\r\n"
//			    + "\"place_id\":\"" + place_id + "\"\r\n"
//			    + "}";
		
		Response res = given()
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
