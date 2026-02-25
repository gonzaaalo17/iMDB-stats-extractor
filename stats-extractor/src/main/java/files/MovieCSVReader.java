package files;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import model.Movie;

public class MovieCSVReader {
    private final String input_path;
    private final String[] headers;

    public MovieCSVReader(String path) {
        this.input_path = path;
        this.headers = new String[]{
                "Poster_Link",
                "Series_Title",
                "Released_Year",
                "Certificate",
                "Runtime",
                "Genre",
                "IMDB_Rating",
                "Overview",
                "Meta_score",
                "Director",
                "Star1",
                "Star2",
                "Star3",
                "Star4",
                "No_of_Votes",
                "Gross"
        };
    }

    public ArrayList<Movie> parseMovieCSV() throws IOException {
        /*
        * This function returns a list of Movie classes for an easy use on stats calc.
        * Movie class includes all possible fields in CSV file with their correct data type and corresponding getter methods.
        * This class uses Apache Commons CSV dependancy for parsing the CSV correctly.
        * Function based on docs found at:
        * https://www.baeldung.com/apache-commons-csv
        * Each data type already parsed at return.
         */

        ArrayList<Movie> data = new ArrayList<>();

        // Try-with-resources opens and closes reader after finishing
        try (Reader in = new FileReader(input_path)) {
            CSVFormat csvFormat = CSVFormat.DEFAULT.builder()
                    .setHeader()
                    .setSkipHeaderRecord(true)
                    .build();

            Iterable<CSVRecord> records = csvFormat.parse(in);

            // Iterates through records and fills class movie
            for (CSVRecord record : records) {
                Movie movie = new Movie(
                        record.get(headers[0]).trim(),
                        record.get(headers[1]).trim(),
                        record.get(headers[2]).trim(),
                        record.get(headers[3]).trim(),
                        record.get(headers[4]).replace(" min", "").trim(),
                        record.get(headers[5]).trim(),
                        record.get(headers[6]).trim(),
                        record.get(headers[7]).trim(),
                        record.get(headers[8]).trim(),
                        record.get(headers[9]).trim(),
                        record.get(headers[10]).trim(),
                        record.get(headers[11]).trim(),
                        record.get(headers[12]).trim(),
                        record.get(headers[13]).trim(),
                        record.get(headers[14]).trim(),
                        record.get(headers[15]).trim()
                );
                data.add(movie); // Adds object to Movie list
            }
        }

    return data;
    }
}
