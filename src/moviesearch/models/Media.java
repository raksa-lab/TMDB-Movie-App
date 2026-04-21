package moviesearch.models;

public abstract class Media {
    protected int id;
    protected String title;
    protected String releaseDate;
    protected double rating;

    public Media() {
    }

    public Media(int id, String title, String releaseDate, double rating) {
        this.id = id;
        this.title = title;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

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

    public abstract String getMediaType();

    @Override
    public String toString() {
        return String.format("Media{id=%d, title='%s', releaseDate='%s', rating=%.1f}",
                id, title, releaseDate, rating);
    }
}