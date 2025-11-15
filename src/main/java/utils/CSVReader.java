package utils;

import org.apache.commons.csv.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {

    
    public static String[] readCSV(String path) {
        try (Reader reader = new FileReader(path)) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);

            for (CSVRecord record : records) {
                List<String> vals = new ArrayList<>();
                record.forEach(vals::add);
                return vals.toArray(new String[0]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
