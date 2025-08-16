package testcases2;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class GetBookingById {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://webapps.tekstac.com";
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Config.properties\\config.property");
		
		Properties p = new Properties();
		p.load(fis);
		
		Response res = given()
				.header("Accept","application/json")
				.header("Authorization","Bearer "+p.getProperty("access_token"))
			.when()
				.get("/TrainAPI/BookingService/viewBookingById/1001")
			.then()
				.statusCode(200)
				.extract().response();
		System.out.println(res.asPrettyString());

	}

}
