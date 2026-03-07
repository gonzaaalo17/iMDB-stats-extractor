package model;

import org.apache.commons.csv.CSVRecord;

import java.util.List;

public record Movie (String seriesTitle, int released_Year, int runtime, double IMDB_Rating, String director, List<String> stars){
        // this factory method permits creating a Movie object starting from the record
        public static Movie createFromCsv(CSVRecord record){
            return new Movie(
                    record.get("Series_Title").trim(),
                    Tools.safeParseInt(record.get("Released_Year").trim()),
                    Tools.safeParseInt(record.get("Runtime").replace(" min", "").trim()),
                    Tools.safeParseFloat(record.get("IMDB_Rating").trim()),
                    record.get("Director"),
                    List.of(record.get("Star1").trim(),record.get("Star2").trim(),record.get("Star3").trim(),record.get("Star4").trim())
            );
        }
}

