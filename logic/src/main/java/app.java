import com.opencsv.CSVParser;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import com.twelvedata.client.ApiClient;
import com.twelvedata.client.ApiException;
import com.twelvedata.client.Twelvedata;
import com.twelvedata.client.api.MarketDataApi;
import com.twelvedata.client.errors.TwelvedataApiException;
import com.twelvedata.client.model.GetTimeSeries200Response;
import com.twelvedata.client.model.IntervalEnum;
import com.twelvedata.client.model.TimeSeriesItem;
import org.example.logic.Exchange;
import org.example.logic.Stock;
import org.example.logic.Wrapper.Https;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class app {
    public static void main(String[] args) throws ApiException, IOException, InterruptedException {
        try (CSVReader reader = new CSVReader(Files.newBufferedReader(Path.of("C:/Users/maxmi/OneDrive/Escritorio/Proyectopoo/logic/src/main/java/org/example/logic/resources/ai_student_impact_dataset.csv")))) {
            List<String[]> allRows = reader.readAll();
            for(int i=0; i<allRows.size(); i++) {
                System.out.println();
                for(int j = 0; j < allRows.getFirst().length; j++)
                    System.out.printf(allRows.get(i)[j]+" ");
            }
        } catch (CsvException e) {
            throw new RuntimeException(e);
        }
    }
}
