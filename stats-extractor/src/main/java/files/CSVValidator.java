package files;

import model.Movie;
import org.apache.commons.csv.CSVRecord;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;

/*
 * CSVValidator is responsible for ensuring the validity and sanity of CSV data
 * before it is processed into Movie objects.
 * In accordance to requirements 12, 13:
 * 12. Should we need to check the validity/sanity of the input CSV file? Yes, you must!
 * 13. What happens if a column is missing from the input CSV file?
 *      If the missing column is necessary for calculating a statistic, display an appropriate error message.
 *      If the missing column is not necessary for calculating statistics, proceed.
 * It is called from the CSV Reader so a validity check is made on data before filling Movie class.
*/

public class CSVValidator {
    List<String> allHeaders;
    String[] importantHeaders;

    public CSVValidator(List<String> allHeaders, String[] importantHeaders) {
        this.allHeaders = allHeaders;
        this.importantHeaders = importantHeaders;
    }

    public void validateColumns() throws MissingColumnException {
        /*
        * Checking all the important headers are present
        * Using lambda switch permits us to ,eventually in the Future, add special checking
        * For composed attributes (like "Stars")
         */

        for(String header : this.importantHeaders){
            boolean check = switch (header){
                case "Stars" -> new HashSet<>(this.allHeaders).containsAll(List.of("Star1", "Star2", "Star3", "Star4"));
                default -> this.allHeaders.contains(header);
            };

            if(!check)
                throw new MissingColumnException(header);
        }
    }

    public Movie checkSanity(CSVRecord record) {
        /*
        * This function takes each CSV record and ensures the date is the correct data type.
        * Also performs some additional checks that ensure consistency of data.
        * If relevant data on a row is not available or does not fulfill checks,
        * it is nulled for the statistics by setting value to 0.
        * This is according to requirement 14:
        * 14. What happens if a value related to an attribute that is useful for calculating a statistic is missing?
        * Do not consider that row when calculating the specific statistic.
         */

        int year = safeParseInt(record.get("Released_Year").trim());
        int runtime = safeParseInt(record.get("Runtime").replace(" min", "").trim());
        float rating = safeParseFloat(record.get("IMDB_Rating").trim());
        String title = record.get("Series_Title").trim();
        String director = record.get("Director").trim();
        List<String> stars = List.of(record.get("Star1").trim(),record.get("Star2").trim(),record.get("Star3").trim(),record.get("Star4").trim());

        // Additional checks
        if(runtime <= 0) runtime = 0;
        if(rating < 0 || rating > 10) rating = (float) 0;
        if(year > LocalDateTime.now().getYear()) year = 0;

        return new Movie(title,year,runtime,rating,director,stars);
    }

    private static Integer safeParseInt(String string) {
        if (string.isEmpty())
            return 0;

        try {
            return Integer.parseInt(string.replace(",", "")); // This is in case it has commas like on gross
        } catch (NumberFormatException e){
            return 0;
        }
    }

    private static Float safeParseFloat(String string) {
        if (string.isEmpty())
            return (float) 0;

        try {
            return Float.parseFloat(string);
        } catch (NumberFormatException e) {
            return (float) 0;
        }
    }
}

