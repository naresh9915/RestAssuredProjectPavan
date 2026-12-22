package day4;

import static org.hamcrest.Matchers.*;

import org.hamcrest.core.StringContains;
import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class HeaderCopyTest {

	@Test
	public void headerTest() {
	
		Response response = given()
		
		.when()
		.get("https://www.google.com/")
		.then()
		//.log().headers()
		.statusCode(200)
		.header("Content-Type", containsString("text/html"))
		.extract().response();
		
		//extract specific header
		String headerValue = response.getHeader("Content-Type");
		System.out.println("Value of Header Content-Type:>>"+headerValue);
		
		//extract all the header and print
		Headers headers = response.getHeaders();
		for( Header h:headers) {
			System.out.println(h.getName()+":>>>>>"+h.getValue());
		}
		
		
		
	}
}
