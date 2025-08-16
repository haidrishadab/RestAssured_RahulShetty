package testcases;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class PutRequest {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://rahulshettyacademy.com";
		Properties p = new Properties();
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Config.properties\\config.property");
		p.load(fis);
		
		
		String putBody = "{\r\n"
			    + "\"place_id\":\"" + p.getProperty("place_id") + "\",\r\n"
			    + "\"address\":\"70 winter walk, INDIA\",\r\n"
			    + "\"key\":\"qaclick123\"\r\n"
			    + "}";
		
		Response res = given()
			.queryParam("key", "qaclick123")
			.queryParam("place_id", p.getProperty("place_id").toString())
			.body(putBody)
		.when()
			.put("/maps/api/place/update/json")
		.then()
			.statusCode(200)
			.extract().response();
		System.out.println(res.asPrettyString());
			

	}

}
