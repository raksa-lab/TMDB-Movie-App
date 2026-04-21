package moviesearch.models;

/**
 * TVShow class extending Media with TV show-specific attributes.
 * Demonstrates the extensibility of the OOP design.
 * Can be used for future expansion to TV show search functionality.
 */
public class TVShow extends Media {
    private int numberOfSeasons;
    private int numberOfEpisodes;
    private String status;
    private String overview;
    private String language;

    /**
     * Default constructor
     */
    public TVShow() {
        super();
    }

    /**
     * Parameterized constructor
     */
    public TVShow(int id, String title, String releaseDate, double rating,
                  int numberOfSeasons, int numberOfEpisodes, String status) {
        super(id, title, releaseDate, rating);
        this.numberOfSeasons = numberOfSeasons;
        this.numberOfEpisodes = numberOfEpisodes;
        this.status = status;
    }

    // Getters and Setters
    public int getNumberOfSeasons() {
        return numberOfSeasons;
    }

    public void setNumberOfSeasons(int numberOfSeasons) {
        this.numberOfSeasons = numberOfSeasons;
    }

    public int getNumberOfEpisodes() {
        return numberOfEpisodes;
    }

    public void setNumberOfEpisodes(int numberOfEpisodes) {
        this.numberOfEpisodes = numberOfEpisodes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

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

    @Override
    public String getMediaType() {
        return "TV Show";
    }

    /**
     * Get display string for seasons and episodes
     * @return Formatted string showing seasons and episodes count
     */
    public String getSeasonsEpisodesDisplay() {
        return String.format("%d Season(s), %d Episode(s)", numberOfSeasons, numberOfEpisodes);
    }

    @Override
    public String toString() {
        return String.format("TVShow{id=%d, title='%s', releaseDate='%s', rating=%.1f, seasons=%d, episodes=%d, status='%s'}",
                id, title, releaseDate, rating, numberOfSeasons, numberOfEpisodes, status);
    }
}