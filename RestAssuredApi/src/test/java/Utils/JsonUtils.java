package Utils;

import java.io.File;
import java.io.IOException;
import java.util.Map;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import io.restassured.response.Response;


public class JsonUtils {

    private static ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Read JSON file and return as JsonNode
     */
    public static JsonNode readJsonFile(String filePath) throws IOException {
        return objectMapper.readTree(new File(filePath));
    }

    /**
     * Read JSON file and return as String
     */
    public static String readJsonFileAsString(String filePath) throws IOException {
        return objectMapper.readTree(new File(filePath)).toString();
    }

    /**
     * Get value from JSON using key (dot notation for nested keys)
     */
    public static String getValueFromJson(String filePath, String jsonKey) throws IOException {
        JsonNode node = readJsonFile(filePath);
        JsonNode valueNode = node.at("/" + jsonKey.replace(".", "/"));
        return valueNode.isMissingNode() ? null : valueNode.asText();
    }

    /**
     * Get value using JSONPath expression
     */
    public static Object getValueFromJsonPath(String filePath, String jsonPath) throws IOException {
        String jsonString = readJsonFileAsString(filePath);
        return JsonPath.read(jsonString, jsonPath);
    }

    /**
     * Update JSON file with new key-value pairs
     */
    public static void updateJsonFile(String filePath, Map<String, Object> updates) throws IOException {
        File file = new File(filePath);
        JsonNode node = readJsonFile(filePath);

        updates.forEach((key, value) -> {
            ((com.fasterxml.jackson.databind.node.ObjectNode) node).putPOJO(key, value);
        });

        objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, node);
    }

    /**
     * Write a new JSON file from JsonNode
     */
    public static void writeJsonFile(String filePath, JsonNode node) throws IOException {
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), node);
    }
    /**
     * Validate JSON response against JSON Schema (schema file in resources folder)
     */
    public static void validateJsonSchema(Response response, String schemaFileName) {
        response.then().assertThat().body(matchesJsonSchemaInClasspath(schemaFileName));
    }
    
    // -------------------- UTILITY: FLATTEN JSON (Optional Advanced) --------------------

    /**
     * Flatten JSON file into Map<String, JsonNode> for easy access to all leaf values
     */
    public static Map<String, JsonNode> flattenJson(String filePath) throws IOException {
        JsonNode root = readJsonFile(filePath);
        Map<String, JsonNode> result = new java.util.HashMap<>();
        java.util.Stack<java.util.Map.Entry<JsonNode, String>> stack = new java.util.Stack<>();
        stack.push(new java.util.AbstractMap.SimpleEntry<>(root, ""));

        while (!stack.isEmpty()) {
            java.util.Map.Entry<JsonNode, String> current = stack.pop();
            JsonNode node = current.getKey();
            String path = current.getValue();

            if (node.isObject()) {
                node.fields().forEachRemaining(entry -> {
                    String newPath = path.isEmpty() ? entry.getKey() : path + "." + entry.getKey();
                    stack.push(new java.util.AbstractMap.SimpleEntry<>(entry.getValue(), newPath));
                });
            } else if (node.isArray()) {
                int index = 0;
                for (JsonNode item : node) {
                    String newPath = path + "[" + index + "]";
                    stack.push(new java.util.AbstractMap.SimpleEntry<>(item, newPath));
                    index++;
                }
            } else {
                result.put(path, node);
            }
        }
        return result;
    }
    public static String extractString(Response response, String jsonPath) {
        if (response == null || jsonPath == null || jsonPath.isEmpty()) {
            return null;
        }
        try {
            return response.jsonPath().getString(jsonPath);
        } catch (Exception e) {
            System.err.println("Error extracting JSON value for path '" + jsonPath + "': " + e.getMessage());
            return null;
        }
    }

    // for calling all method in test methods
    @Test
    public void call() throws IOException {
    	
    	String filePath = "src/test/resources/user.json";
//Read JSON as JsonNode
        JsonNode jsonNode = readJsonFile(filePath);
        System.out.println("Full JSON:\n" + jsonNode.toPrettyString());
    //Read JSON as String	
        String jsonString = JsonUtils.readJsonFileAsString(filePath);
        System.out.println("JSON String: " + jsonString);
        
        //Get value by key (dot notation for nested keys)
        String userName = JsonUtils.getValueFromJson(filePath, "user.name");
        String userId = JsonUtils.getValueFromJson(filePath, "user.id");

        System.out.println("Name: " + userName);  // Alice
        System.out.println("ID: " + userId);      // 101
        
        //Get value using JSONPath

        String email = (String) JsonUtils.getValueFromJsonPath(filePath, "$.user.email");
        Boolean active = (Boolean) JsonUtils.getValueFromJsonPath(filePath, "$.active");

        System.out.println("Email: " + email);    // alice@example.com
        System.out.println("Active: " + active);  // true
        
        //Update JSON file dynamically

        Map<String, Object> updates = Map.of(
            "user.name", "Bob",
            "active", false
        );

        JsonUtils.updateJsonFile(filePath, updates);
        System.out.println("JSON updated successfully!");
        
        //Write a new JSON file
        JsonNode newNode = JsonUtils.readJsonFile(filePath);
        JsonUtils.writeJsonFile("src/test/resources/user_copy.json", newNode);
        System.out.println("JSON file copied successfully!");
    	//
        // Validate JSON schema
		
		  Response response = null; // = given() .baseUri("https://api.example.com") .when()
		//  .get("/users/101");
		 
        JsonUtils.validateJsonSchema(response, "schemas/user_schema.json");

        System.out.println("JSON Schema validation passed!");
        
        // call falten method

        // Flatten JSON
        Map<String, JsonNode> flatJson = JsonUtils.flattenJson(filePath);

        // Example: get values from flattened JSON
        String userName1 = flatJson.get("user.name").asText();
        int userId1 = flatJson.get("user.id").asInt();
        String firstRole = flatJson.get("user.roles[0]").asText();
        boolean isActive = flatJson.get("active").asBoolean();

    }
}