package moviesearch.utils;

/**
 * Constants class containing API configuration and URLs
 */
public class Constants {
    // TMDB API Configuration
    public static final String BASE_URL = "https://api.themoviedb.org/3";
    public static final String API_KEY = "9c6f592b98974c8e65ea89181beab308";
    public static final String BEARER_TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI5YzZmNTkyYjk4OTc0YzhlNjVlYTg5MTgxYmVhYjMwOCIsIm5iZiI6MTc3NjcwMjEwMC4wNTc5OTk4LCJzdWIiOiI2OWU2NTI5NDY5M2U4YjA1ZTkyNWMwYWQiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.E8QpnMk5LABRK01FTRMONh3ClQYKEEFkQvlC5eeGzHU";

    // API Endpoints
    public static final String SEARCH_MOVIES_ENDPOINT = "/search/movie";
    public static final String MOVIE_DETAILS_ENDPOINT = "/movie";
    public static final String MOVIE_VIDEOS_ENDPOINT = "/movie/{id}/videos";

    // YouTube URL for trailers
    public static final String YOUTUBE_WATCH_URL = "https://www.youtube.com/watch?v=";

    // TMDB Image base URL
    public static final String TMDB_IMAGE_BASE = "https://image.tmdb.org/t/p/w500";

    // UI Colors (ANSI escape codes)
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";
    public static final String ANSI_BOLD = "\u001B[1m";
}