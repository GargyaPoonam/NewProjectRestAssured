package Tests;

import org.testng.annotations.Test;

import BaseTest.BaseClass;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UserMockAPITest extends BaseClass {

	@Test
	public void getUserTest() {

		given().baseUri("http://localhost:8080").when().get("/users/1").then().statusCode(200)
				.body("name", equalTo("Sarita")).body("role", equalTo("QA"));
	}

}
