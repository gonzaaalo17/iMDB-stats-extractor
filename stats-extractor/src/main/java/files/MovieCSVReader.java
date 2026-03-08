package files;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

import model.Movie;

public class MovieCSVReader {
    private final String input_path;
    private final String[] importantHeaders;

    public MovieCSVReader(String path) {
        this.input_path = path;
        this.importantHeaders = new String[]{
                "Series_Title",
                "Released_Year",
                "Runtime",
                "IMDB_Rating",
                "Director",
                "Stars"
        };
    }

    public List<Movie> parseMovieCSV() throws IOException, MissingColumnException {
        /*
        * This function returns a list of Movie classes for an easy use on stats calc.
        * Movie class includes all possible fields in CSV file with their correct data type and corresponding getter methods.
        * This class uses Apache Commons CSV dependancy for parsing the CSV correctly.
        * Function based on docs found at:
        * https://www.baeldung.com/apache-commons-csv
        * Each data type already parsed at return.
         */

        List<Movie> data = new ArrayList<>();

        // Try-with-resources opens and closes reader after finishing
        try (Reader in = new FileReader(input_path)) {
            CSVFormat csvFormat = CSVFormat.DEFAULT.builder()
                    .setHeader()
                    .setSkipHeaderRecord(true)
                    .build();

            // reading all the headers to make sure that the importants ones are in there
            CSVParser reader = csvFormat.parse(in);
            List<String> allHeaders = reader.getHeaderNames();
            CSVValidator validator = new CSVValidator(allHeaders, this.importantHeaders);
            validator.validateColumns();

            // Iterates through records and fills class movie
            for (CSVRecord record : reader) {
                List<Object> saneRecord = validator.checkSanity(record);
                data.add(Movie.createFromCsv(saneRecord)); // Adds object to Movie list
            }
        }

        return data;
    }
}
