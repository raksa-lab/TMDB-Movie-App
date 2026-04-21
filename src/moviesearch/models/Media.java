package moviesearch.models;

/**
 * Abstract parent class representing generic media content.
 * Contains common attributes shared by movies and TV shows.
 */
public abstract class Media {
    protected int id;
    protected String title;
    protected String releaseDate;
    protected double rating;

    /**
     * Default constructor
     */
    public Media() {
    }

    /**
     * Parameterized constructor
     * @param id The unique identifier
     * @param title The title of the media
     * @param releaseDate The release date
     * @param rating The rating/vote average
     */
    public Media(int id, String title, String releaseDate, double rating) {
        this.id = id;
        this.title = title;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    /**
     * Abstract method to display media type
     * @return The type of media (Movie, TV Show, etc.)
     */
    public abstract String getMediaType();

    @Override
    public String toString() {
        return String.format("Media{id=%d, title='%s', releaseDate='%s', rating=%.1f}",
                id, title, releaseDate, rating);
    }
}