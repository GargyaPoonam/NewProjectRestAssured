package Clients;
import java.util.*;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import Utils.POQueryparambuilder;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;

public class POCreationethod  extends BaseClass{
	LoginJsp login = new LoginJsp();
	
	@Test
	public void createPO() {
		Map<String, Object> poParams =
				Utils.POQueryparambuilder.buildPOParams(
		            641,
		            931,
		            "PO",
		            1,
		            781,
		            "ORDER_GUIDE",
		            0,
		            0,
		            "<SUPPLIER>781</SUPPLIER><AMT>100</AMT><TRX_CURRENCY></TRX_CURRENCY>",
		            0,
		            6200000000L,
		            "01/31/2026 13:15:24",
		            "seperate"
		        );

		Response response =
		    given()
	        .cookie("JSESSIONID", login.getloginSessionIDJ())
		        .contentType(ContentType.URLENC)
		        .queryParams(poParams)
		    .when()
		        .post("/j4/POCreate.jsp");
		String responseBody = response.asString();
		System.out.println(responseBody);


	}

}
