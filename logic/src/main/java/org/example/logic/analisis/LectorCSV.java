package org.example.logic.analisis;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LectorCSV {

    public static List<String[]> leer(String ruta) {
        return leer(new File(ruta));                        // sobrecarga: mismo metodo con otro tipo de parametro
    }

    public static List<String[]> leer(File archivo) {
        try (CSVReader reader = new CSVReader(Files.newBufferedReader(Path.of(archivo.toURI())))) {
            return reader.readAll();
        } catch (CsvException | IOException e) {
            throw new RuntimeException(e);
        }
    }
}
