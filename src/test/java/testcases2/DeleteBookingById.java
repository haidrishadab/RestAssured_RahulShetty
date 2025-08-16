package testcases2;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class DeleteBookingById {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Config.properties\\config.property");
		Properties p =new Properties();
		p.load(fis);
		
		RestAssured.baseURI="https://webapps.tekstac.com/";
		
		Response res = given()
				.header("Content-Type","application/x-www-form-urlencoded")
				.header("Authorization","Bearer "+p.getProperty("access_token"))
			.when()
				.delete("/TrainAPI/BookingService/deleteBookingById/1001")
			.then()
				.statusCode(200)
				.extract().response();
			System.out.println(res.asPrettyString());

	}

}
