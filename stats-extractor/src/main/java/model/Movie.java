package model;

import java.util.List;

public record Movie (String seriesTitle, int released_Year, int runtime, double IMDB_Rating, String director, List<String> stars){
        // this factory method permits creating a Movie object starting from the record
        public static Movie createFromCsv(List<Object> record){
            return new Movie(
                    (String) record.get(0),                 // seriesTitle
                    (Integer) record.get(1),                // released_Year
                    (Integer) record.get(2),                // runtime
                    ((Float) record.get(3)).doubleValue(),  // rating comes as Float
                    (String) record.get(4),                 // director
                    (List<String>) record.get(5)            // stars
            );
        }
}

