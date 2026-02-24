package model;

public class Movie {
    /*
    * This class receives data from reader and parses safely the data to corresponding data type if necessary.
    * The aim is easy access to data everytime using the getter methods.
    * If any of the values got is null or an empty string, the value for that object will be null / empty string.
    * So it should be discarded when calculating stats.
    *
    * It was decided to use Integer, Float instead of primitive int, float as they are nullable:
    * https://stackoverflow.com/questions/8660691/what-is-the-difference-between-integer-and-int-in-java
     */

    private String link;
    private String title;
    private Integer year;
    private String certificate;
    private Integer runtime;
    private String genre;
    private Float rating;
    private String overview;
    private Integer metaScore;
    private String director;
    private String star1;
    private String star2;
    private String star3;
    private String star4;
    private Integer nrVotes;
    private Integer gross;

    public Movie(String link,
                 String title,
                 String year,
                 String certificate,
                 String runtime,
                 String genre,
                 String rating,
                 String overview,
                 String metaScore,
                 String director,
                 String star1,
                 String star2,
                 String star3,
                 String star4,
                 String nrVotes,
                 String gross) {
        this.link = link;
        this.title = title;
        this.year = safeParseInt(year);
        this.certificate = certificate;
        this.runtime = safeParseInt(runtime);
        this.genre = genre;
        this.rating = safeParseFloat(rating);
        this.overview = overview;
        this.metaScore = safeParseInt(metaScore);
        this.director = director;
        this.star1 = star1;
        this.star2 = star2;
        this.star3 = star3;
        this.star4 = star4;
        this.nrVotes = safeParseInt(nrVotes);
        this.gross = safeParseInt(gross);
    }

    private Integer safeParseInt(String string){
        if (string.isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(string.replace(",", "")); // This is in case it has commas like on gross
        } catch (NumberFormatException e){
            return null;
        }
    }

    private Float safeParseFloat(String string){
        if (string.isEmpty()) {
            return null;
        }
        try {
            return Float.parseFloat(string);
        } catch (NumberFormatException e){
            return null;
        }
    }

    public String getLink() {
        return link;
    }

    public String getTitle() {
        return title;
    }

    public Integer getYear() {
        return year;
    }

    public String getCertificate() {
        return certificate;
    }

    public Integer getRuntime() {
        return runtime;
    }

    public String getGenre() {
        return genre;
    }

    public Float getRating() {
        return rating;
    }

    public String getOverview() {
        return overview;
    }

    public Integer getMetaScore() {
        return metaScore;
    }

    public String getDirector() {
        return director;
    }

    public String getStar1() {
        return star1;
    }

    public String getStar2() {
        return star2;
    }

    public String getStar3() {
        return star3;
    }

    public String getStar4() {
        return star4;
    }

    public Integer getNrVotes() {
        return nrVotes;
    }

    public Integer getGross() {
        return gross;
    }
}
