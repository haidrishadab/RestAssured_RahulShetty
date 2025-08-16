package testcases2;

import io.restassured.RestAssured;
import static org.hamcrest.Matchers.*;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class AddBooking {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://webapps.tekstac.com";
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Config.properties\\config.property");
		
		Properties p = new Properties();
		p.load(fis);
		
		Response res = given()
				.header("Content-Type","application/x-www-form-urlencoded")
				.header("Accept","application/json")
				.header("Authorization","Bearer "+p.getProperty("access_token"))
				.formParam("bookingId", "15")
	            .formParam("bookingDate", "01/01/2022")
	            .formParam("departCity", "Coimbatore")
	            .formParam("arrivalCity", "Chennai")
	            .formParam("passengerCount", "3")
	            .formParam("trainName", "ChennaiExpress")
	            .formParam("passengerName", "Sam")
	            .formParam("trainClass", "ThirdAC")
	            .formParam("ticketType", "GENERAL")
	          .when()
	          	.post("/TrainAPI/BookingService/addBooking")
	          .then()
	          	.statusCode(200)
	          	.body("bookingId", notNullValue())
	          	.extract().response();
		System.out.println(res.asPrettyString());

	}

}
