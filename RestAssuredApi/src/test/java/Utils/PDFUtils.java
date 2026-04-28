package Utils;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class PDFUtils {

    /**
     * Extract text from PDF byte array
     */
    public static String extractTextFromBytes(byte[] pdfBytes) throws IOException {
        PDDocument document = PDDocument.load(new ByteArrayInputStream(pdfBytes));
        PDFTextStripper pdfStripper = new PDFTextStripper();
        String text = pdfStripper.getText(document);
        document.close();
        return text;
    }

    /**
     * Extract text from REST-assured Response (PDF)
     */
    public static String extractTextFromResponse(Response response) throws IOException {
        byte[] pdfBytes = response.asByteArray();
        return extractTextFromBytes(pdfBytes);
    }

    /**
     * Validate if PDF contains specific text
     */
    public static boolean validateTextInPdf(Response response, String expectedText) throws IOException {
        String pdfText = extractTextFromResponse(response);
        return pdfText.contains(expectedText);
    }

    /**
     * Validate if PDF matches regex pattern
     */
    public static boolean validatePatternInPdf(Response response, String regexPattern) throws IOException {
        String pdfText = extractTextFromResponse(response);
        Pattern pattern = Pattern.compile(regexPattern);
        Matcher matcher = pattern.matcher(pdfText);
        return matcher.find();
    }

    /**
     * Download PDF from API and return text
     */
    public static String downloadPdfAndExtractText(String token, String baseUri, String endpoint, 
                                                    java.util.Map<String, Object> queryParams) throws IOException {
        Response response = io.restassured.RestAssured.given()
                .log().all()
                .baseUri(baseUri)
                .header("token", token)
                .header("content-type", "application/pdf")
                .queryParams(queryParams)
        .when()
                .get(endpoint)
        .then()
                .log().all()
                .statusCode(200)
                .extract()
                .response();

        return extractTextFromResponse(response);
    }
    
    // Query params for API
    public void methodCalling() throws IOException {
    	 String token = "your_token_here";
         String baseUri = "http://65.0.225.210:3005";
         String endpoint = "/api/v1/reports/download";
    Map<String, Object> queryParams = new HashMap<>();
    queryParams.put("reportId", 123);

    // -------------------- 1. Download PDF and extract text --------------------
    String pdfText = downloadPdfAndExtractText(token, baseUri, endpoint, queryParams);
    System.out.println("PDF Content:\n" + pdfText);

    // -------------------- 2. Validate PDF contains specific text --------------------
    Response pdfResponse = RestAssured.given()
            .header("token", token)
            .queryParams(queryParams)
            .get(baseUri + endpoint)
            .then()
            .statusCode(200)
            .extract()
            .response();

    boolean containsText =validateTextInPdf(pdfResponse, "Report for User 123");
    System.out.println("PDF Text Validation: " + containsText);

    // -------------------- 3. Validate PDF matches regex pattern --------------------
    boolean regexMatch = validatePatternInPdf(pdfResponse, "\\d{4}-\\d{2}-\\d{2}"); // YYYY-MM-DD
    System.out.println("PDF Regex Validation: " + regexMatch);

    // -------------------- 4. Extract text from PDF bytes (optional) --------------------
    byte[] pdfBytes = pdfResponse.asByteArray();
    String textFromBytes = extractTextFromBytes(pdfBytes);
    System.out.println("Extracted Text from Bytes:\n" + textFromBytes);
}}