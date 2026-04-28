package Utils;

import io.restassured.RestAssured;

public class postapi {
	
public void test() {
	RestAssured.given()
    .baseUri("https://api.example.com")
.when()
    .get("/users")
.then()
    .statusCode(200);		
	}
}
