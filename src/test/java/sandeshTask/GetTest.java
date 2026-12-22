package sandeshTask;

import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import validationUtility.Validation;

import static io.restassured.RestAssured.*;

public class GetTest {

	@Test
	public void getTest() {
		Response res = given()
		.contentType(ContentType.JSON)
		.relaxedHTTPSValidation()
		.when()
		.get("https://reqres.in/api/users")
		.then()
		.statusCode(Validation.statuscode)
		.body("total_pages", equalTo(Validation.totalPages))
		.log().all()
		.extract().response();
		int pages = res.jsonPath().getInt("total_pages");
		System.out.println(pages);
		
	}
}
