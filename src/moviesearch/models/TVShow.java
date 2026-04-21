package moviesearch.models;

public class TVShow extends Media {
    private int numberOfSeasons;
    private int numberOfEpisodes;
    private String status;
    private String overview;
    private String language;

    public TVShow() {
        super();
    }

    public TVShow(int id, String title, String releaseDate, double rating,
                  int numberOfSeasons, int numberOfEpisodes, String status) {
        super(id, title, releaseDate, rating);
        this.numberOfSeasons = numberOfSeasons;
        this.numberOfEpisodes = numberOfEpisodes;
        this.status = status;
    }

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

    public String getSeasonsEpisodesDisplay() {
        return String.format("%d Season(s), %d Episode(s)", numberOfSeasons, numberOfEpisodes);
    }

    @Override
    public String toString() {
        return String.format("TVShow{id=%d, title='%s', releaseDate='%s', rating=%.1f, seasons=%d, episodes=%d, status='%s'}",
                id, title, releaseDate, rating, numberOfSeasons, numberOfEpisodes, status);
    }
}