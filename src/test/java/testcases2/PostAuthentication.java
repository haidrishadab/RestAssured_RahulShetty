package testcases2;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PostAuthentication {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		RestAssured.baseURI="https://webapps.tekstac.com";
		
		Response res = given()
				.contentType("application/x-www-form-urlencoded")
				.formParam("username", "user1")
				.formParam("password","pass123")
			.when()
				.post("/OAuthRestApi/webapi/auth/login")
			.then()
				.statusCode(200)
				.extract().response();
		String auth_code = res.jsonPath().getString("auth_code");
		System.out.println(auth_code);
		
		Properties p = new Properties();
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Config.properties\\config.property");
		p.load(fis);
		p.setProperty("auth_code", auth_code);
		FileOutputStream fos = new FileOutputStream(".\\src\\test\\resources\\Config.properties\\config.property");
		p.store(fos, null);
		

	}

}
