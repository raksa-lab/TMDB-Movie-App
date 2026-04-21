package moviesearch.models;

/**
 * Movie class extending Media with additional movie-specific attributes.
 * Represents a movie with overview, language, trailer URL, and poster.
 */
public class Movie extends Media {
    private String overview;
    private String language;
    private String trailerUrl;
    private String posterPath;
    private String originalLanguage;

    /**
     * Default constructor
     */
    public Movie() {
        super();
    }

    /**
     * Parameterized constructor
     */
    public Movie(int id, String title, String releaseDate, double rating,
                 String overview, String language, String posterPath) {
        super(id, title, releaseDate, rating);
        this.overview = overview;
        this.language = language;
        this.posterPath = posterPath;
    }

    // Getters and Setters
    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getTrailerUrl() {
        return trailerUrl;
    }

    public void setTrailerUrl(String trailerUrl) {
        this.trailerUrl = trailerUrl;
    }

    public String getPosterPath() {
        return posterPath;
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }

    public String getOriginalLanguage() {
        return originalLanguage;
    }

    public void setOriginalLanguage(String originalLanguage) {
        this.originalLanguage = originalLanguage;
    }

    /**
     * Get full poster URL
     * @return Full URL to the movie poster image
     */
    public String getFullPosterUrl() {
        if (posterPath != null && !posterPath.isEmpty()) {
            return "https://image.tmdb.org/t/p/w500" + posterPath;
        }
        return "N/A";
    }

    @Override
    public String getMediaType() {
        return "Movie";
    }

    /**
     * Get a truncated overview for table display
     * @param maxLength Maximum characters to show
     * @return Truncated overview string
     */
    public String getTruncatedOverview(int maxLength) {
        if (overview == null || overview.isEmpty()) {
            return "N/A";
        }
        if (overview.length() <= maxLength) {
            return overview;
        }
        return overview.substring(0, maxLength - 3) + "...";
    }

    /**
     * Get formatted trailer URL for display
     * @return Trailer URL or "N/A" if not available
     */
    public String getDisplayTrailerUrl() {
        if (trailerUrl != null && !trailerUrl.isEmpty()) {
            return trailerUrl;
        }
        return "N/A";
    }

    @Override
    public String toString() {
        return String.format("Movie{id=%d, title='%s', releaseDate='%s', rating=%.1f, language='%s', trailer='%s'}",
                id, title, releaseDate, rating, language, trailerUrl);
    }
}