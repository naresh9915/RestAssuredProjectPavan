package practice;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class JSON_Schema_Validation {

	@Test
	public void getTest() {
		given()
		.relaxedHTTPSValidation()
		.contentType(ContentType.JSON)
		.when()
		  .get("https://api.restful-api.dev/objects")
		.then()
		  .statusCode(200)
		  
		 // .body(JsonSchemaValidator.matchesJsonSchema(new File("C:\\Users\\HP\\eclipse-workspace\\RestAssuredProject\\src\\test\\resources\\restfulschema.json")));
		.body(matchesJsonSchemaInClasspath("restfulschema.json"));
		   Assert.assertTrue(true, "JSON Schema Validation PASSED");

		   System.out.println("JSON Schema Validation PASSED");
		   
	}
}
