package org.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.json.JSONObject;
import org.json.JSONArray;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;


public class HuggingFaceInference {
    public static void main(String[] args) {
        // Text prompt to send to the model
        String prompt = "Once upon a time";

        HttpRequest request = buildRequestToModel(prompt);

        try {
            // Create the HttpClient
            HttpClient client = HttpClient.newHttpClient();

            // Send the request and get the response
            System.out.println("Sending to Hugging Face prompt: " + prompt);
            System.out.println();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            String fileName = "response.txt";
            saveResponseToFile(response, fileName);

            extractAndPrintContent(response.body());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static HttpRequest buildRequestToModel(String prompt) {
        // Hugging Face Inference API URL
        String url = "https://router.huggingface.co/v1/chat/completions";

        // API Key (replace with your own key)
        String apiKey = System.getenv("HUGGING_FACE_API_KEY");;

        // Create JSON body for the request
        JSONObject jsonBody = new JSONObject();
        jsonBody.put("options", Map.of("use_cache", false));  // Optional: control cache behavior
        jsonBody.put("model", "openai/gpt-oss-20b:together");
        jsonBody.put("stream", false);

        JSONArray messages = new JSONArray();
        JSONObject userMessage = new JSONObject();
        userMessage.put("role", "user");
        userMessage.put("content", prompt);
        messages.put(userMessage);

        jsonBody.put("messages", messages);

        // return the HTTP POST request
        return HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody.toString(), StandardCharsets.UTF_8))
                .build();
    }

    private static void saveResponseToFile(HttpResponse<String> response, String filePath) throws IOException {
        String body = response.body();

        // Use a try-with-resources block for automatic resource management
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(body);
        }
    }

    private static void extractAndPrintContent(String jsonBody) {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            // 1. Parse the JSON string into a JsonNode object
            JsonNode rootNode = objectMapper.readTree(jsonBody);

            // 2. Navigate the JSON tree to find the "content" field
            JsonNode choicesNode = rootNode.path("choices");

            if (choicesNode.isArray() && choicesNode.size() > 0) {
                // Get the first item in the "choices" array
                JsonNode firstChoice = choicesNode.get(0);

                // Get the "message" object
                JsonNode messageNode = firstChoice.path("message");

                // Get the "content" field
                JsonNode contentNode = messageNode.path("content");

                // 3. Check if the content field exists and is a text value
                if (!contentNode.isMissingNode() && contentNode.isTextual()) {
                    String content = contentNode.asText();
                    System.out.println("Model response:");
                    System.out.println(content);
                } else {
                    System.out.println("Could not find the 'content' field or it was not a string.");
                }
            } else {
                System.out.println("The 'choices' array was empty or not an array.");
            }

        } catch (IOException e) {
            System.err.println("Error parsing JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }
}