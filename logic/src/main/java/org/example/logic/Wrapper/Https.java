package org.example.logic.Wrapper;
import org.json.JSONObject;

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
                .header("x-goog-api-key", System.getenv().getOrDefault("GEMINI_API_KEY", "")) // key en variable de entorno, no en GitHub
                .POST(HttpRequest.BodyPublishers.ofString("{\n" +
                        "  \"model\": \"gemini-3.5-flash-lite\",\n" +
                        "  \"input\": \""+body+"\",\n" +
                        "  \"generation_config\": {\n" +
                        "    \"thinking_level\": \"low\"\n" +
                        "  }\n" +
                        "}"))
                .header("Content-Type","application/json")
                .build();
        return client.send(request,HttpResponse.BodyHandlers.ofString());
    }
    public static String response(HttpResponse<String> file){
      return (String) new JSONObject(file.body()).getJSONArray("steps")
              .getJSONObject(1)
              .getJSONArray("content")
              .getJSONObject(0)
              .get("text");
    }
}
