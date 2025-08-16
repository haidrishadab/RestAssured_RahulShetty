package testcases;
import static io.restassured.RestAssured.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PostRequest {
	public static String place_id;

	public static void main(String[] args) throws FileNotFoundException, IOException {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		String reqBody="{\r\n"
				+ " \"location\": {\r\n"
				+ " \"lat\": -38.383494,\r\n"
				+ " \"lng\": 33.427362\r\n"
				+ " },\r\n"
				+ " \"accuracy\": 50,\r\n"
				+ " \"name\": \"Frontline house\",\r\n"
				+ " \"phone_number\": \"(+91) 983 893 3937\",\r\n"
				+ " \"address\": \"29, side layout, cohen 09\",\r\n"
				+ " \"types\": [\r\n"
				+ " \"shoe park\",\r\n"
				+ " \"shop\"\r\n"
				+ " ],\r\n"
				+ " \"website\": \"http://google.com\",\r\n"
				+ " \"language\": \"French-IN\"\r\n"
				+ "}";
		Response res = given()
		.queryParam("key", "qaclick123")
			.header("Content-Type","application/json")
			.body(reqBody)
		.when()
			.post("/maps/api/place/add/json")
		.then()
			.statusCode(200)
			.extract().response();
		
	System.out.println(res.asPrettyString());
	place_id=res.jsonPath().getString("place_id");
//	System.out.println(place_id);

	
	Properties p = new Properties();
	FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Config.properties\\config.property");
	p.load(fis);
	p.setProperty("place_id", place_id);
	FileOutputStream fos = new FileOutputStream(".\\src\\test\\resources\\Config.properties\\config.property");
	p.store(fos, null);
	System.out.println("Properties set successfully");
	}
	

}
