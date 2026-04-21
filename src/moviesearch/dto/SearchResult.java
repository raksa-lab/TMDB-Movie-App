package moviesearch.dto;

import moviesearch.models.Movie;
import java.util.List;

/**
 * Data Transfer Object for search results from TMDB API.
 * Wraps the paginated movie search response.
 */
public class SearchResult {
    private int page;
    private List<Movie> results;
    private int totalPages;
    private int totalResults;

    // Field names matching TMDB API response (for Gson parsing)
    // Note: Gson uses field names directly, but API returns total_pages and total_results
    // We'll handle this with custom parsing in MovieService

    /**
     * Default constructor
     */
    public SearchResult() {
    }

    /**
     * Parameterized constructor
     */
    public SearchResult(int page, List<Movie> results, int totalPages, int totalResults) {
        this.page = page;
        this.results = results;
        this.totalPages = totalPages;
        this.totalResults = totalResults;
    }

    // Getters and Setters
    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public List<Movie> getResults() {
        return results;
    }

    public void setResults(List<Movie> results) {
        this.results = results;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(int totalResults) {
        this.totalResults = totalResults;
    }

    /**
     * Check if there is a next page
     * @return true if more pages exist
     */
    public boolean hasNextPage() {
        return page < totalPages;
    }

    /**
     * Check if there is a previous page
     * @return true if not on first page
     */
    public boolean hasPreviousPage() {
        return page > 1;
    }

    /**
     * Check if results are empty
     * @return true if no results found
     */
    public boolean isEmpty() {
        return results == null || results.isEmpty();
    }

    @Override
    public String toString() {
        return String.format("SearchResult{page=%d, totalResults=%d, totalPages=%d, resultCount=%d}",
                page, totalResults, totalPages, results != null ? results.size() : 0);
    }
}