package org.example.logic.Wrapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Https{
   public static HttpResponse<String> post(String body) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newBuilder().build();
        HttpRequest request = HttpRequest
                .newBuilder()
                .uri(URI.create("https://generativelanguage.googleapis.com/v1beta/interactions"))
                .header("x-goog-api-key","AIzaSyCOm_zTNHw1y4mE-RUwfDcPuTWjXeq1sHY")
                .POST(HttpRequest.BodyPublishers.ofString("{\n" +
                        "  \"model\": \"gemini-3.1-flash-lite\",\n" +
                        "  \"input\": \""+body+"\",\n" +
                        "  \"generation_config\": {\n" +
                        "    \"thinking_level\": \"low\"\n" +
                        "  }\n" +
                        "}"))
                .header("Content-Type","application/json")
                .build();
        return client.send(request,HttpResponse.BodyHandlers.ofString());
    }
}
