package testcases;

import static io.restassured.RestAssured.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteRequest {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		Properties p = new Properties();
		FileInputStream fis = new FileInputStream(".\\\\src\\\\test\\\\resources\\\\Config.properties\\\\config.property");
		p.load(fis);
		
//		String delBody="{\r\n"
//				+ " \"place_id\":"+p.getProperty("place_id")+"\r\n"
//				+ "}";
		
		String delBody = "{\r\n"
			    + "\"place_id\":\"" + p.getProperty("place_id") + "\"\r\n"
			    + "}";
		
		Response res = given()
			.queryParam("key", "qaclick123")
			.header("Content-Type","application/json")
			.body(delBody)
		.when()
			.delete("/maps/api/place/delete/json")
		.then()
			.statusCode(200)
			.log().body()
			.extract().response();
			
		System.out.println(res.asPrettyString());
			
			

	}

}
