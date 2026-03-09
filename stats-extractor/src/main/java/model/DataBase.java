package model;

import java.util.*;
import java.util.stream.Collectors;

/*
TODO:controlla il range degli index che sia all interno di quelli disponibili
*/


/*
* this static class calculates all the statistics,for more it contains all the movies read in the input file,and
* along the statistic are calculated,a Set of results is stored,to be easily
* exported at the moment the statistics need to be written in the output file
* */
public class DataBase {
    private static List<Movie> movies;
    private static Set<Statistic> results;

    // this class get from outside the list of movies
    public static void setDataBase(List<Movie> list){
        movies = List.copyOf(list);
        results = new HashSet<>();
    }

    public static Set<Statistic> exportResults(){
        Set<Statistic> safeCopy = Set.copyOf(results);
        drainResults();
        return safeCopy;
    }

    public static void drainResults(){
        results.clear();
    }

    public static Statistic totalMovies(){
        return statManager("Total movies",String.valueOf(movies.size()));
    }

    public static Statistic averageRunTime(){
        return statManager("Average RunTime", movies.stream()
                .filter(movie -> movie.runtime() > 0)
                .mapToInt(Movie::runtime)
                .average()
                .orElse(0) + " min");
    }

    // The following classes have been programmed to ensure that not only
    // the top data are extracted,but rather any position in the ranking,
    // in case other positions are requested in the future
    public static Statistic getActorActress(int index){
        Map<String, Long> counts = movies.stream()
                .flatMap(m -> m.stars().stream())
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        String value = counts
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .skip(index - 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse("Sconosciuto");

        return statManager("#"+index+" Most present actor/actress", value);
    }

    public static Statistic getProductiveYear(int index){
        Map<Integer, Long> counts = movies.stream()
                .filter(movie -> movie.released_Year() > 0)
                .map(Movie::released_Year)
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        String value = counts
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                .skip(index - 1)
                .map(entry -> String.valueOf(entry.getKey()))
                .findFirst()
                .orElse("Sconosciuto");

        return statManager("#"+index+" Most productive year", value);
    }

    public static Statistic getDirector(int index){
        Map<String, Double> counts = movies.stream()
                .collect(Collectors.groupingBy(Movie::director, Collectors.averagingDouble(Movie::IMDB_Rating)));

        String value = counts
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .skip(index - 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse("Sconosciuto");

        return statManager("#"+index+" Greatest director", value);
    }

    // method that create a Statistic objet adding it to the results List
    private static Statistic statManager(String description, String value){
        Statistic stat = new Statistic(description,value);
        results.add(stat);
        return stat;
    }

}
