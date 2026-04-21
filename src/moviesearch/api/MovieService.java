package moviesearch.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import moviesearch.dto.SearchResult;
import moviesearch.dto.VideoResponse;
import moviesearch.models.Movie;
import moviesearch.utils.Constants;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for movie-related API operations.
 * Handles searching, getting details, and fetching trailers.
 */
public class MovieService {
    private final ApiClient apiClient;

    /**
     * Constructor
     */
    public MovieService() {
        this.apiClient = new ApiClient();
    }

    /**
     * Search for movies by title
     * @param query The search query (movie title)
     * @param page The page number (1-based)
     * @return SearchResult containing movies and pagination info
     */
    public SearchResult searchMovies(String query, int page) throws Exception {
        String encodedQuery = ApiClient.urlEncode(query);
        String queryString = String.format("query=%s&page=%d", encodedQuery, page);

        String response = apiClient.get(Constants.SEARCH_MOVIES_ENDPOINT, queryString);

        return parseSearchResponse(response);
    }

    /**
     * Get detailed information for a specific movie
     * @param movieId The movie ID
     * @return Movie object with full details
     */
    public Movie getMovieDetails(int movieId) throws Exception {
        String endpoint = Constants.MOVIE_DETAILS_ENDPOINT + "/" + movieId;
        String response = apiClient.get(endpoint);

        return parseMovieDetails(response);
    }

    /**
     * Get videos/trailers for a specific movie
     * @param movieId The movie ID
     * @return List of VideoResponse objects
     */
    public List<VideoResponse> getMovieVideos(int movieId) throws Exception {
        String endpoint = Constants.MOVIE_DETAILS_ENDPOINT + "/" + movieId + "/videos";
        String response = apiClient.get(endpoint);

        return parseVideosResponse(response);
    }

    /**
     * Get the trailer URL for a movie
     * @param movieId The movie ID
     * @return YouTube URL for the trailer, or null if not found
     */
    public String getTrailerUrl(int movieId) {
        try {
            List<VideoResponse> videos = getMovieVideos(movieId);

            // Find first YouTube trailer
            for (VideoResponse video : videos) {
                if (video.isTrailer() && video.isYouTube()) {
                    return video.getYouTubeUrl();
                }
            }

            // If no trailer, return first YouTube video
            for (VideoResponse video : videos) {
                if (video.isYouTube()) {
                    return video.getYouTubeUrl();
                }
            }
        } catch (Exception e) {
            // Return null if error fetching videos
        }
        return null;
    }

    /**
     * Get movie details with trailer URL included
     * @param movieId The movie ID
     * @return Movie with trailer URL populated
     */
    public Movie getMovieWithTrailer(int movieId) throws Exception {
        Movie movie = getMovieDetails(movieId);
        String trailerUrl = getTrailerUrl(movieId);
        movie.setTrailerUrl(trailerUrl);
        return movie;
    }

    /**
     * Parse the search response JSON
     */
    private SearchResult parseSearchResponse(String json) {
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();

        SearchResult result = new SearchResult();
        result.setPage(root.get("page").getAsInt());
        result.setTotalPages(root.get("total_pages").getAsInt());
        result.setTotalResults(root.get("total_results").getAsInt());

        JsonArray resultsArray = root.getAsJsonArray("results");
        List<Movie> movies = new ArrayList<>();

        for (int i = 0; i < resultsArray.size(); i++) {
            JsonObject movieJson = resultsArray.get(i).getAsJsonObject();
            Movie movie = parseMovieFromJson(movieJson);
            movies.add(movie);
        }

        result.setResults(movies);
        return result;
    }

    /**
     * Parse movie details JSON
     */
    private Movie parseMovieDetails(String json) {
        JsonObject movieJson = JsonParser.parseString(json).getAsJsonObject();
        return parseMovieFromJson(movieJson);
    }

    /**
     * Parse a movie object from JSON
     */
    private Movie parseMovieFromJson(JsonObject json) {
        Movie movie = new Movie();

        movie.setId(json.has("id") && !json.get("id").isJsonNull() ?
                json.get("id").getAsInt() : 0);

        movie.setTitle(json.has("title") && !json.get("title").isJsonNull() ?
                json.get("title").getAsString() : "Unknown");

        movie.setReleaseDate(json.has("release_date") && !json.get("release_date").isJsonNull() ?
                json.get("release_date").getAsString() : "N/A");

        movie.setRating(json.has("vote_average") && !json.get("vote_average").isJsonNull() ?
                json.get("vote_average").getAsDouble() : 0.0);

        movie.setOverview(json.has("overview") && !json.get("overview").isJsonNull() ?
                json.get("overview").getAsString() : "");

        movie.setOriginalLanguage(json.has("original_language") && !json.get("original_language").isJsonNull() ?
                json.get("original_language").getAsString() : "en");

        movie.setLanguage(json.has("original_language") && !json.get("original_language").isJsonNull() ?
                json.get("original_language").getAsString() : "en");

        movie.setPosterPath(json.has("poster_path") && !json.get("poster_path").isJsonNull() ?
                json.get("poster_path").getAsString() : null);

        return movie;
    }

    /**
     * Parse the videos response JSON
     */
    private List<VideoResponse> parseVideosResponse(String json) {
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();
        JsonArray resultsArray = root.getAsJsonArray("results");

        List<VideoResponse> videos = new ArrayList<>();

        for (int i = 0; i < resultsArray.size(); i++) {
            JsonObject videoJson = resultsArray.get(i).getAsJsonObject();
            VideoResponse video = new VideoResponse();

            video.setId(videoJson.has("id") ? videoJson.get("id").getAsString() : null);
            video.setKey(videoJson.has("key") ? videoJson.get("key").getAsString() : null);
            video.setName(videoJson.has("name") ? videoJson.get("name").getAsString() : null);
            video.setSite(videoJson.has("site") ? videoJson.get("site").getAsString() : null);
            video.setType(videoJson.has("type") ? videoJson.get("type").getAsString() : null);
            video.setSize(videoJson.has("size") ? videoJson.get("size").getAsInt() : 0);

            videos.add(video);
        }

        return videos;
    }

    /**
     * Search for movies and fetch trailers for each
     * Note: This makes additional API calls, use sparingly
     * @param query The search query
     * @param page The page number
     * @return SearchResult with trailer URLs populated
     */
    public SearchResult searchMoviesWithTrailers(String query, int page) throws Exception {
        SearchResult result = searchMovies(query, page);

        // Fetch trailer for each movie (limit to first 5 for performance)
        int limit = Math.min(5, result.getResults().size());
        for (int i = 0; i < limit; i++) {
            Movie movie = result.getResults().get(i);
            String trailerUrl = getTrailerUrl(movie.getId());
            movie.setTrailerUrl(trailerUrl);
        }

        return result;
    }
}