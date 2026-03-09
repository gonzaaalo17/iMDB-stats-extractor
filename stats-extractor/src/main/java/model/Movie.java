package model;

import java.util.List;

public record Movie (String seriesTitle, int released_Year, int runtime, double IMDB_Rating, String director, List<String> stars){}


