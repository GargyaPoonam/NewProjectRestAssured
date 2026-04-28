package Clients;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class GetApiPractice {
	String uri ="http://65.0.225.210:3005/api/v1/users/list?page=1&size=30&mobile=2223334441";
	String token ="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI1ZjFkNjdhNDAzZjRjNDFkMmNlM2RiZGIiLCJpZCI6IjVmMWQ2N2E0MDNmNGM0MWQyY2UzZGJkYiIsImVtYWlsIjoiYW1pdHlhZGF2QHJlYWwxMS5jb20iLCJpYXQiOjE3NzUwMjg0MTYsImV4cCI6MTc3NjMyNDQxNn0.O2a6P3RPBJd_vYuGdv31hQ1QRJ_z8-z0siyfXoZvU44";


	//	@Test
	public void getApi() {


		given().baseUri("http://65.0.225.210:3005").header("token", token)
		.header("Content-Type", "application/json")
		.queryParam("page", 1)
		.queryParam("size", 30)
		.queryParam("mobile", "2223334441")
		.when().get("/api/v1/users/list").then().statusCode(200).body("result[0]._id",equalTo("6399674ac769a020df60d697"));
	}

	//	@Test
	public void getiD() {
		RestAssured.baseURI ="http://65.0.225.210:3005";
		Response resp = given().header("token", token)
				.header("Content-Type", "application/json")
				.queryParam("page", 1)
				.queryParam("size", 30)
				.queryParam("mobile", "2223334441")
				.when().get("/api/v1/users/list");
		String name = resp.jsonPath().getString("result[0].first_name");
		System.out.println(name);

	}

	public  RequestSpecification getRequestSpec() {
		return new RequestSpecBuilder()
				.setBaseUri("http://65.0.225.210:3005")
				.addHeader("Content-Type", "application/json")
				.addHeader("token", token)
				.build();
	}


	public ResponseSpecification getResponseSpec() {

		return new ResponseSpecBuilder()
				.expectStatusCode(200)
				.build();
	}

//	@Test
	public void getJsonResponse() {
		given()
		.spec(getRequestSpec())
		.queryParam("page", 1)
		.queryParam("size", 30)
		.queryParam("mobile", "2223334441")
		.when().get("/api/v1/users/list")
		.then()
		.spec(getResponseSpec())
		.log().body();
	}

//	@Test
	public void ValidateJSonSchema() {
		given()
		.spec(getRequestSpec())
		.queryParam("page", 1)
		.queryParam("size", 30)
		.queryParam("mobile", "2223334441")
		.when().get("/api/v1/users/list")
		.then()
		.spec(getResponseSpec())
		.log().body()
		.assertThat()
        .body(matchesJsonSchemaInClasspath("userSchema.json"));

	}
	
//	@Test
	public void getHtmlData() {
		 Response resp = given()
		            .baseUri("https://www.google.com")
		    .when()
		            .get("/search?q=staragile.com");

		    String html = resp.getBody().asString();
	        System.out.println(html);

		    Document doc = Jsoup.parse(html);

		    Elements links = doc.select("a");

		    for (Element link : links) {
		        System.out.println(link.attr("href"));
		    }
		
	}
	
	}

