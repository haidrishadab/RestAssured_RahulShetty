package testcases2;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class GetToken {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://webapps.tekstac.com";
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Config.properties\\config.property");
		
		Properties p = new Properties();
		p.load(fis);
		Response res = given()
				.contentType("application/x-www-form-urlencoded")
				.formParam("auth_code",p.getProperty("auth_code"))
			.when()
				.post("/OAuthRestApi/webapi/auth/token")
			.then()
				.statusCode(200)
				.extract().response();
		String access_token = res.jsonPath().getString("access_token");
		p.setProperty("access_token", access_token);
		FileOutputStream fos = new FileOutputStream(".\\\\src\\\\test\\\\resources\\\\Config.properties\\\\config.property");
		p.store(fos, null);
	}

}
