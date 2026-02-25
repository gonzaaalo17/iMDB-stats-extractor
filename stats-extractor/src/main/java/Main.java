import files.MovieCSVReader;
import model.Movie;
import files.UserPreferences;

import java.io.IOException;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {

        UserPreferences config = new UserPreferences();
        try {
            config.setInputOutputPaths();
            String input_path = config.getInput_path();

            // Reads input path from user preferences file
            MovieCSVReader reader = new MovieCSVReader(input_path);
            ArrayList<Movie> data = reader.parseMovieCSV();

            // Random test
            Movie random_movie = data.get(2);
            System.out.println("Random movie title: " + random_movie.getTitle());

        //IO Exception handles exceptions like FileNotFoundException
        } catch (IOException e) {
            System.out.println("I/O error occurred: " + e.getMessage());
            System.out.println("Check user-preferences file at: " + config.getConfig_path());
        }
    }
}
