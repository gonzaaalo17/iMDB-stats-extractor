import files.MissingColumnException;
import files.MovieCSVReader;
import files.MovieCSVWriter;
import model.DataBase;
import files.UserPreferences;
import model.Statistic;

import java.io.IOException;
import java.util.Set;


public class Main {
    public static void main(String[] args) {

        UserPreferences config = new UserPreferences();
        try {

            config.setInputOutputPaths();
            String input_path = config.getInput_path();
            String output_path = config.getOutput_path();

            // Reads input path from user preferences file
            MovieCSVReader reader = new MovieCSVReader(input_path);

            // We instantiate the DB
            DataBase.setDataBase(reader.parseMovieCSV());
            DataBase.totalMovies();
            DataBase.averageRunTime();
            DataBase.getActorActress(10);
            DataBase.getProductiveYear(10);
            DataBase.getDirector(10);

            // Gets stats
            Set<Statistic> stats = DataBase.exportResults();

            // Writes stats on output file located in output_path from user preferences file
            MovieCSVWriter writer = new MovieCSVWriter(output_path, stats);
            writer.writeStats();

        // IO Exception handles exceptions like FileNotFoundException
        } catch (IOException e) {
            System.out.println("I/O error occurred: " + e.getMessage());
            System.out.println("Check user-preferences file at: " + config.getConfig_path());

        // There is a missing column for calculating a statistic.
        } catch (MissingColumnException e) {
            System.out.println(e.getMessage());
            System.out.println("Statistics cannot be computed. Review input file.");
        }
    }
}
