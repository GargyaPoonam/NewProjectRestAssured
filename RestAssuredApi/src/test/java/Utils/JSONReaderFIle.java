package Utils;

import java.io.File;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JSONReaderFIle {
	
	
	public void JsonReader() throws IOException {
		 ObjectMapper mapper = new ObjectMapper();
	        JsonNode root = mapper.readTree(new File("data.json"));

	        iterateJson(root);	
	}
	
    private static void iterateJson(JsonNode node) {
    	if(node.isObject()) {
    		Iterator<Map.Entry<String,JsonNode>> fields =node.fields();
    		while(fields.hasNext()) {
    			Map.Entry<String,JsonNode> entry =fields.next();
    			String key = entry.getKey();
    			JsonNode value =entry.getValue();
                System.out.println("Key: " + key + ", Value: " + value);
                iterateJson(value);

    		}
    	}
    	else if(node.isArray()) {
    		for(JsonNode item :node) {
    			iterateJson(item);
    			
    		}
    	}
    	else {
    		System.out.println(node.asText());
    	}

    }
   
        public static void main(String[] args) throws Exception {

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(new File("data.json"));

            Stack<JsonNode> stack = new Stack<>();
            stack.push(root);

            while (!stack.isEmpty()) {
                JsonNode node = stack.pop();

                if (node.isObject()) {
                    Iterator<Map.Entry<String, JsonNode>> fields = node.fields();

                    while (fields.hasNext()) {
                        Map.Entry<String, JsonNode> entry = fields.next();
                        String key = entry.getKey();
                        JsonNode value = entry.getValue();

                        System.out.println("Key: " + key + ", Value: " + value);

                        stack.push(value); // process nested
                    }

                } else if (node.isArray()) {
                    for (JsonNode item : node) {
                        stack.push(item);
                    }

                } else {
                    System.out.println("Value: " + node.asText());
                }
            }
        }
        
        public void windowIterator() {
        	WebDriver driver = new ChromeDriver();
        	String mainwindow = driver.getWindowHandle();
        	Set<String> windows = driver.getWindowHandles();
        	Iterator<String> iterator = windows.iterator();
        	while(iterator.hasNext()) {
        		String tabs =iterator.next();
        		if(!tabs.equals(mainwindow)) {
        			driver.switchTo().window(tabs);
        		}
        		else {
        			driver.switchTo().window(mainwindow);
        		}
        	}
        	
        }
        
        
        public Map<String, JsonNode> jsonFileReader(String fileName) throws IOException {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(new File(fileName));

            Map<String, JsonNode> result = new HashMap<>();

            // Stack will store pair of (node, path)
            Stack<Map.Entry<JsonNode, String>> stack = new Stack<>();
            stack.push(new AbstractMap.SimpleEntry<>(root, ""));

            while (!stack.isEmpty()) {
                Map.Entry<JsonNode, String> current = stack.pop();
                JsonNode node = current.getKey();
                String path = current.getValue();

                if (node.isObject()) {
                    Iterator<Map.Entry<String, JsonNode>> fields = node.fields();
                    while (fields.hasNext()) {
                        Map.Entry<String, JsonNode> entry = fields.next();
                        String newPath = path.isEmpty()
                                ? entry.getKey()
                                : path + "." + entry.getKey();

                        stack.push(new AbstractMap.SimpleEntry<>(entry.getValue(), newPath));
                    }

                } else if (node.isArray()) {
                    int index = 0;
                    for (JsonNode item : node) {
                        String newPath = path + "[" + index + "]";
                        stack.push(new AbstractMap.SimpleEntry<>(item, newPath));
                        index++;
                    }

                } else {
                    // Leaf node → store it
                    result.put(path, node);
                }
            }

            return result;
        }
    }

