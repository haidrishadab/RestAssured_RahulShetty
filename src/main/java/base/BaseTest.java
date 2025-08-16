package base;

import utilities.LoadConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.IOException;
import java.io.PrintStream;

import utilities.LoadConfig;

public class BaseTest {

	static RequestSpecification reqSpec;
    static ResponseSpecification resSpec;

    public static RequestSpecification setup() throws IOException {
        if (reqSpec == null) {
            PrintStream log = new PrintStream("src/test/resources/logger/restassured_log.txt");

            String baseURI = LoadConfig.loadConfig().getProperty("BASE_URI"); 

            reqSpec = new RequestSpecBuilder()
                    .setBaseUri(baseURI)
                    .setContentType(ContentType.JSON)
                    .addFilter(RequestLoggingFilter.logRequestTo(log))
                    .addFilter(ResponseLoggingFilter.logResponseTo(log))
                    .build();
        }
        return reqSpec;
    }

    public static ResponseSpecification responseSpec() {
        if (resSpec == null) {
            resSpec = new ResponseSpecBuilder()
                    .expectStatusCode(200)
                    .expectContentType(ContentType.JSON)
                    .build();
        }
        return resSpec;
    }
}
