import files.MovieCSVReader;
import model.DataBase;
import model.Movie;
import files.UserPreferences;
import model.Statistic;

import javax.xml.crypto.Data;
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

            // We instantiate the DB
            DataBase.setDataBase(reader.parseMovieCSV());
            DataBase.totalMovies();
            DataBase.averageRunTime();
            DataBase.getActorActress(10);
            DataBase.getProductiveYear(10);
            DataBase.getDirector(10);

            DataBase.exportResults().forEach(movie-> System.out.println(STR."\{movie.description()}:\{movie.value()}"));



        //IO Exception handles exceptions like FileNotFoundException
        } catch (IOException e) {
            System.out.println("I/O error occurred: " + e.getMessage());
            System.out.println("Check user-preferences file at: " + config.getConfig_path());
        }
    }
}
