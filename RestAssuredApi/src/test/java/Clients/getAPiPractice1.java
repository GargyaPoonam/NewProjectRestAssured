package Clients;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.Assert;
import org.testng.annotations.Test;

import Utils.JsonUtils;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class getAPiPractice1 {
	String token ="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI1ZjFkNjdhNDAzZjRjNDFkMmNlM2RiZGIiLCJpZCI6IjVmMWQ2N2E0MDNmNGM0MWQyY2UzZGJkYiIsImVtYWlsIjoiYW1pdHlhZGF2QHJlYWwxMS5jb20iLCJpYXQiOjE3NzUxMzQ5ODIsImV4cCI6MTc3NjQzMDk4Mn0.WiCKPHzBqMACZ0Mli8yrLff0Maj8T4pm6KyNLLEKVDo";

//	@Test
	public void validateJsonSchema() {
		RestAssured.baseURI ="http://65.0.225.210:3005";
		Response resp = given().header("token", token)
				.header("Content-Type", "application/json")
				.queryParam("page", 1)
				.queryParam("size", 30)
				.queryParam("mobile", "2223334441")
				.when().get("/api/v1/users/list");

		JsonUtils.validateJsonSchema(resp, "userSchema.json");
	}
//	@Test(enabled =true)
	public void getApi() {
		RestAssured.given().log().all().baseUri("http://65.0.225.210:3005")
		.header("token",token)
		.header("content-type","application/json")
		.queryParam("page",1)
		.queryParam("size", 30)
		.queryParam("mobile", "2223334441")
		.when().get("/api/v1/users/list")
		.then().log().all().statusCode(200);
	}

//	@Test(enabled =true)
	public void GetuserName() {
		Response response =RestAssured.given().baseUri("http://65.0.225.210:3005")
				.header("token",token)
				.header("content-type","application/json")
				.queryParam("page",1)
				.queryParam("size", 30)
				.queryParam("mobile", "4444455555")
				.when().get("/api/v1/users/list");
		String email = JsonUtils.extractString(response,"result[0].email"); //response.jsonPath().getString("result[0].email");
		Assert.assertEquals(email, "poonamgpg6@gmail.com");
		System.out.println(email);

	}
	
@Test
	
	public void getApiuserid() {

	Response response =	given().baseUri("http://65.0.225.210:3005").header("token", token)
		.header("Content-Type", "application/json")
		.queryParam("page", 1)
		.queryParam("size", 30)
		.queryParam("mobile", "1111000000")
		.when().get("/api/v1/users/list");//.then().statusCode(200);//.body("result[0]._id",equalTo("6399674ac769a020df60d697"));
	  System.out.println("Status code: " + response.statusCode());
	    System.out.println("Response body: " + response.asString());
}
}
