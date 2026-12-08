package org.example.logic.Wrapper;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Https{
   public static HttpResponse<String> post(String body) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newBuilder().build();
        HttpRequest request = HttpRequest
                .newBuilder()
                .uri(URI.create("https://generativelanguage.googleapis.com/v1beta/interactions"))
                .header("x-goog-api-key","")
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
    public static String response(HttpResponse<String> file){
      return (String) new JSONObject(file.body()).getJSONArray("steps")
              .getJSONObject(1)
              .getJSONArray("content")
              .getJSONObject(0)
              .get("text");
    }
    public static List<String[]> csvparser(String path){
        try (CSVReader reader = new CSVReader(Files.newBufferedReader(Path.of(path)))) {
            return reader.readAll();
        } catch (CsvException | IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static List<String[]> csvparser(File path){
        try (CSVReader reader = new CSVReader(Files.newBufferedReader(Path.of(path.toURI())))) {
            return reader.readAll();
        } catch (CsvException | IOException e) {
            throw new RuntimeException(e);
        }
    }
}
