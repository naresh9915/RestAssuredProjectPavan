package day4;

import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.Cookie;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CookiesCopyTest {

	@Test
	public void cookiesTest() {
	
		Response response = given()
		.when()
		.get("https://www.google.com/")
		.then()
		.statusCode(200)
		.cookie("AEC", notNullValue())
		.extract().response();
		
		//extract a specific cookies
		String cookieValue = response.getCookie("AEC");
		System.out.println("Value of 'AEC' Cookie: "+cookieValue);
		//extract all cookies
		Map<String, String> allCookies = response.getCookies();
		System.out.println(allCookies);
		//extract all cookies with key and value
		for(String key:allCookies.keySet()) {
			System.out.println(key+":>>>"+allCookies.get(key));
		}
		//Get detailed information about cookie.
		Cookie cookie_info = response.getDetailedCookie("AEC");
		System.out.println(cookie_info.getDomain());
		System.out.println(cookie_info.getPath());
		System.out.println(cookie_info.getName());
		System.out.println(cookie_info.getValue());
		System.out.println(cookie_info.getExpiryDate());
		System.out.println(cookie_info.isSecured());
		System.out.println(cookie_info.isHttpOnly());
	}
}
