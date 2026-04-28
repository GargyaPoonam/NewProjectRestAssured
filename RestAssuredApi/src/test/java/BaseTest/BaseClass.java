package BaseTest;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

// ✅ IMPORTANT: WireMock static imports
import static com.github.tomakehurst.wiremock.client.WireMock.*;

import com.github.tomakehurst.wiremock.WireMockServer;

import Mock.MockServer;

public class BaseClass {

    static WireMockServer wireMockServer = new WireMockServer(8080);

    @BeforeClass
    public static void setup() {
    	 MockServer.startServer();
         MockServer.mockGetUser();
        wireMockServer.start();
        configureFor("localhost", 8080);
        
     // RestAssured.baseURI = // "http://65.0.225.210:3005";
    }

    @AfterClass
    public static void stopServer() {
        wireMockServer.stop();
        MockServer.stopServer();

    }

    // ✅ Stub method
    public void stubAPI() {
        stubFor(get(urlEqualTo("/users"))
            .willReturn(aResponse()
                .withStatus(200)
                .withHeader("Content-Type", "application/json")
                .withBody("{ \"id\": 1, \"name\": \"Sarita\" }")));
    }

    @Test
    public void testMockAPI() {

        // ✅ Call stub before API hit
        stubAPI();

        given()
            .baseUri("http://localhost:8080")
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .body("name", equalTo("Sarita"));
    }
}