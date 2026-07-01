import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task3 {

    public static void main(String[] args) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();

        JsonNode valuesJson = objectMapper.readTree(Task3.class.getClassLoader().getResourceAsStream(args[0]));
        JsonNode testsJson = objectMapper.readTree(Task3.class.getClassLoader().getResourceAsStream(args[1]));

        Map<Integer, String> results = new HashMap<>();

        JsonNode valuesArray = valuesJson.get("values");

        for (JsonNode valueNode : valuesArray) {
            int id = valueNode.get("id").asInt();
            String value = valueNode.get("value").asText();

            results.put(id, value);
        }

        fillValues(testsJson, results);

        objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(args[2]), testsJson);
    }

    private static void fillValues(JsonNode node, Map<Integer, String> results) {
        if (node.isObject()) {
            ObjectNode objectNode = (ObjectNode) node;

            if (objectNode.has("id") && objectNode.has("value")) {
                int id = objectNode.get("id").asInt();

                if (results.containsKey(id)) {
                    objectNode.put("value", results.get(id));
                }
            }

            Iterator<JsonNode> children = objectNode.elements();

            while (children.hasNext()) {
                JsonNode child = children.next();
                fillValues(child, results);
            }
        }

        if (node.isArray()) {
            for (JsonNode child : node) {
                fillValues(child, results);
            }
        }
    }

}
