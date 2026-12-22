package practice;

import static org.hamcrest.MatcherAssert.*;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CRUD_OperationTest {
	String id;

	@Test(priority = 1)
	public void postTest() {
	
		 // Create data JSON object
        JSONObject data = new JSONObject();
        
        data.put("year", 2019);
        data.put("price", 1849.99);
        data.put("CPU model", "Intel Core i9");
        data.put("Hard disk size", "1 TB");

        // Create main JSON object
        JSONObject requestBody = new JSONObject();

        requestBody.put("name", "Apple MacBook Pro 16");
        requestBody.put("data", data);
		Response res = given()
		.relaxedHTTPSValidation()
		.contentType(ContentType.JSON)
		.body(requestBody.toString())
		.when()
		  .post("https://api.restful-api.dev/objects")
		.then()
		.statusCode(200)
		.log().body()
		.extract().response();
		id = res.jsonPath().getString("id");
		System.out.println("id of the Response body: "+id);
		System.out.println(">>>>>>>>>>>>>>post test >>>>>>>>>>>>>>>>>>>>>>>>");
	}
	
	@Test(priority = 2)
	public void getTest() {
		given()
		.relaxedHTTPSValidation()
		.contentType(ContentType.JSON)
		.pathParam("id",id)
		.when()
		.get("https://api.restful-api.dev/objects/{id}")
		.then()
		  .statusCode(200)
		  .log().body();
		System.out.println(">>>>>>>>>>>>>>>>>>>get test >>>>>>>>>>>>>>>>>>>>>>>>>>");
	}
	
	@Test(priority = 3)
	public void patchUpdateTest() {
		
		JSONObject requestBody = new JSONObject();

        requestBody.put("name", "Apple MacBook Pro 17");
        
        given()
		.relaxedHTTPSValidation()
		.contentType(ContentType.JSON)
		.pathParam("id",id)
		.body(requestBody.toString())
		.when()
		.patch("https://api.restful-api.dev/objects/{id}")
		.then()
		  .statusCode(200)
		  .log().body();
        System.out.println(">>>>>>>>>>>>>>>>>>>update test >>>>>>>>>>>>>>>>>>>>");
        
	}
	
	@Test(priority = 4)
	public void deleteTest() {
		given()
		.relaxedHTTPSValidation()
		.contentType(ContentType.JSON)
		.pathParam("id", id)
		.when()
		.delete("https://api.restful-api.dev/objects/{id}")
		.then()
		  .statusCode(200)
		  .log().body();
		System.out.println(">>>>>>>>>>>>>>>delete test >>>>>>>>>>>>>>>>>>>>>>>");
	}
	
	
}
