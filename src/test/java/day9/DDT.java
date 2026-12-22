package day9;

import static org.hamcrest.Matchers.*;
import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class DDT {

	@Test(priority = 1)
	public void genrateToken() {
	JSONObject obj=new JSONObject();
	obj.put("clientName", "naresh kumar");
	obj.put("clientEmail", "naresh9915@gmail.com");
    
	given()
	  .contentType(ContentType.JSON)
	  .body(obj.toString())
	.when()
	.post("https://simple-books-api.glitch.me/api-clients/")
	.then()
	.statusCode(201)
	.log().all()
	.extract().response();
	}
}
