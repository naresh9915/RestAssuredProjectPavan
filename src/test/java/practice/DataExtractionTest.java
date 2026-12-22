package practice;

import static org.hamcrest.Matchers.*;

import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class DataExtractionTest {

	@Test
	public void getAllDataTest() {
		Response res = given()
		.relaxedHTTPSValidation()
		.contentType(ContentType.JSON)
		.when()
		.get("https://reqres.in/api/users")
		.then()
		.statusCode(200)
		.log().body()
		.extract().response();
		List<Object> ids = res.jsonPath().getList("data.id");
		List<Object> emailIds = res.jsonPath().getList("data.email");
		System.out.println(ids);
		System.out.println(emailIds);
		for(Object emailId:emailIds) {
			if(emailId.equals("emma.wong@reqres.in")) {
				System.out.println(emailId);
			}
		}
		 Map<Object, Object> data = res.jsonPath().getMap("data[1]");
		 
		 JSONObject json = new JSONObject(data);
		System.out.print(json.toString(4));
		
		
	}
}
