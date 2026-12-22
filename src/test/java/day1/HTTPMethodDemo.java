package day1;


import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

/*
  Pre-Condition --given()-->content type,set cookies,add auth,add param,set header info etc
  Action/steps----when()--->get,post,put,delete
  Validation------then()--->validation status code,extract response,extract header cookies & response body
 */

/*
 Validation:
  Status code
  Response Body
  Response Time
  Content Type
  Response String
 */


public class HTTPMethodDemo {

	//Test to retrieve users and validation the response
	@Test
	void getUsers() 
	{
		given()
		  .when()
		     .get("https://reqres.in/api/users?page=2")
		  .then()
		      .statusCode(200)
		      .body("page",equalTo(2))
		      .body(containsString("email"))
		      .header("content-type",equalTo("application/json; charset=utf-8"))
		      .time(lessThan(5000L))
		      .log().all();
		
	}
}
