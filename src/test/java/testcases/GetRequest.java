package testcases;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class GetRequest {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Config.properties\\config.property");
		
		Properties p = new Properties();
		p.load(fis);
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		Response res = given()
			.queryParam("key","qaclick123")
			.queryParam("place_id",p.getProperty("place_id"))
		.when()
			.get("/maps/api/place/get/json")
		.then()
			.statusCode(200)
			.log().body()
			.extract().response();
		System.out.println(res.asPrettyString());
			
		

	}

}
