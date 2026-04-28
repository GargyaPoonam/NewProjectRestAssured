package Clients;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.testng.annotations.Test;
import org.jsoup.Jsoup;

public class getATestAutomationlink {
	Response response;;
	@Test
	public void getATestAutomationlink() {
		baseURI = "https://www.google.com";

		response = given()
				.when()
	            .queryParam("q", "Automation Testing")
				.get("/search");
 Document doc =Jsoup.parse(response.asString());
 Elements link =doc.select("a");
 for(Element links:link) {
	 System.out.println( "all link is :" +links.attr("href"));
 }
	}

}
