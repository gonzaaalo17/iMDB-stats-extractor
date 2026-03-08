package files;

import model.Statistic;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Set;

public class MovieCSVWriter {
    private final String output_path;
    private final Set<Statistic> stats;

    public MovieCSVWriter(String path, Set<Statistic> stats) {
        this.output_path = path;
        this.stats = stats;
    }

    private String[] getHeaders() {
        /*
        * Extracts all the descriptions from stats and generates a list in accordance
        * to the format handled by library.
         */

        ArrayList<String> headers = new ArrayList<>();
        for (Statistic stat : this.stats) {
            headers.add(stat.description());
        }
        return headers.toArray(new String[0]); // Converts to array as Apache Commons CSV does not accept Iterable for headers.
    }

    private ArrayList<String> getValues() {
        /*
         * Extracts all the values from stats and generates a list in accordance
         * to the format handled by library.
         */
        ArrayList<String> values = new ArrayList<>();
        for (Statistic stat : this.stats) {
            values.add(stat.value());
        }
        return values;
    }

    private boolean fileExists() {
        /*
        * Checks if file exists or not
         */
        Path path = Paths.get(this.output_path);
        return Files.exists(path);
    }

    public void writeStats() throws IOException {
        /*
        * This function extracts the necessary data from the stats data structure (from input file)
        * and creates a new csv output file with:
        * Headers -> Description variable from Statistic class
        * Row -> Value variable from Statistic class.
        * Function makes use of Apache Commons CSV writing functionalities.
        * Based on docs found at:
        * https://www.baeldung.com/apache-commons-csv
         */

        String[] headers = this.getHeaders();
        ArrayList<String> values = this.getValues();

        try (
            FileWriter writer = new FileWriter(this.output_path);
            CSVPrinter csv_printer = new CSVPrinter(
                    writer,
                    CSVFormat.DEFAULT.builder().setHeader(headers).build()
            )
        ) {
            csv_printer.printRecord(values);

            /*
            * In accordance to requirement 15:
            *  How should the program behave if the output file already exist?
            * The application should overwrite the existing output file.
            * When it writes the file the first time, it prints something like: "statistics written to /path/to/file".
            * When the file is overwritten it prints something like: "statistics overwritten onto /path/to/file".
             */
            if (this.fileExists()) {
                System.out.println("Statistics overwritten to path: " + this.output_path);
            } else {
                System.out.println("Statistics written to path: " + this.output_path);
            }
        }
    }

}
