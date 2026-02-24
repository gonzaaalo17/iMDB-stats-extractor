import files.MovieCSVReader;
import model.Movie;

import java.io.IOException;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) throws IOException {
        String path = "stats-extractor/src/main/resources/imdb_top_1000.csv";
        MovieCSVReader reader = new MovieCSVReader(path);
        ArrayList<Movie> data = reader.parseMovieCSV();
        Movie random_movie = data.get(2);
        System.out.println("Random movie title: " + random_movie.getTitle());
    }
}
