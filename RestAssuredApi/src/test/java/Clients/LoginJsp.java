package Clients;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;

public class LoginJsp {
	
	public static String getloginSessionIDJ() {
	Response loginResponse =
		    given()
		        .contentType(ContentType.URLENC)
		        .formParam("username", "bss_akushwaha")
		        .formParam("password", "Reset1234")
		        .formParam("sub-id", "641")
		    .when()
		        .post("/j4/login.jsp");
	String sessionId = loginResponse.getCookie("JSESSIONID");

	System.out.println("Session ID: " + sessionId);
	return sessionId;
	}

}
